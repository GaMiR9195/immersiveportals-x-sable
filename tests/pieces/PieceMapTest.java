package ipl.sable.transit;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.entity.Entity;

import java.util.Random;
import java.util.UUID;

/** Headless regressions for finite-aperture voxel and rotational contraption tracking. */
public final class PieceMapTest {
    private static int checks;

    private static void check(boolean ok, String what) {
        if (!ok) throw new AssertionError(what);
        checks++;
    }

    private static IplPieceMap.Aperture aperture(double x) {
        return new IplPieceMap.Aperture(x, 0, 0, 1, 0, 0, 0, 1, 0, 1, 0, 0, 1, 1);
    }

    private static IplPieceMap.Edge edge(int parent, int child, double before, double now) {
        return new IplPieceMap.Edge(parent, child, aperture(now), aperture(before));
    }

    /** Builds a 19-double contraption rotational frame rotated around +Z at anchor (0,0,0), pivot (0.5,0.5,0.5). */
    private static double[] zRotatedFrame(double cumulativeRadians) {
        double c = Math.cos(cumulativeRadians), s = Math.sin(cumulativeRadians);
        double exX = c, exY = s, exZ = 0.0;
        double eyX = -s, eyY = c, eyZ = 0.0;
        double ezX = 0.0, ezY = 0.0, ezZ = 1.0;
        double px = 0.5, py = 0.5, pz = 0.5;
        double ox = px - 0.5 * (exX + eyX + ezX);
        double oy = py - 0.5 * (exY + eyY + ezY);
        double oz = pz - 0.5 * (exZ + eyZ + ezZ);
        return new double[]{
            ox, oy, oz,
            exX, exY, exZ,
            eyX, eyY, eyZ,
            ezX, ezY, ezZ,
            px, py, pz,
            0.0, 0.0, 1.0,
            cumulativeRadians
        };
    }

    public static void main(String[] args) {
        IplPieceMap map = new IplPieceMap();
        IplPieceMap.Edge[] split = {edge(0, 1, 0.2, 0.2)};
        check(map.classify(split, 0.1, 0.5, 0.5) == 1, "surface behind plane of a native split voxel");
        check(map.classify(split, 0.9, 0.5, 0.5) == 0, "native surface in front");
        check(map.classify(new IplPieceMap.Edge[]{edge(0, 1, 1, 1)}, 0.9, 0.5, 0.5) == 0,
            "unpassed voxel behind a finite plane is not stolen");
        map.setLabel(0, 0, 3, 1);
        check(map.classify(split, 0.9, 0.5, 3.5) == 1, "transferred material outside aperture stays transferred");
        map.setLabel(0, 0, 0, 1);
        check(map.classify(new IplPieceMap.Edge[]{edge(0, 1, -20, -20)}, 0.5, 0.5, 0.5) == 1,
            "transferred material on old entry side stays transferred without a reverse crossing");
        map.setLabel(0, 0, 0, 0);
        for (double speed : new double[]{0.4, 1, 32, 33, 64, 1000, 1000000}) {
            IplPieceMap.Edge[] edges = {edge(0, 1, 0, speed)};
            int expected = speed > 0.5 ? 1 : 0;
            check(IplPieceMap.voxelLabel(edges, 0, 0, 0, 0) == expected, "observed speed " + speed);
        }
        check(IplPieceMap.voxelLabel(new IplPieceMap.Edge[]{edge(0, 1, 0, 1000)}, 0, 3, 0, 0) == 0,
            "huge speed does not turn finite aperture into an infinite plane");
        IplPieceMap.Edge[] enter = {edge(0, 1, 0, 1)};
        check(IplPieceMap.voxelLabel(enter, 0, 0, 0, 0) == 1, "one-block insertion");
        map.setLabel(0, 0, 0, 1);
        check(map.classify(new IplPieceMap.Edge[]{edge(0, 1, 1, 0)}, 0.5, 0.5, 0.5) == 0,
            "one-block immediate withdrawal");
        map.setLabel(0, 0, 0, 0);
        IplPieceMap.Edge opposite = new IplPieceMap.Edge(0, 2,
            new IplPieceMap.Aperture(0.2, 0, 0, -1, 0, 0, 0, 1, 0, 1, 0, 0, 1, 1),
            new IplPieceMap.Aperture(0.2, 0, 0, -1, 0, 0, 0, 1, 0, 1, 0, 0, 1, 1));
        check(map.classify(new IplPieceMap.Edge[]{opposite, split[0]}, 0.9, 0.5, 0.5) == 0,
            "U: opposite face cannot steal front arm");
        IplPieceMap.Edge first = edge(0, 1, 0, 4);
        IplPieceMap.Edge nested = edge(1, 2, -2, 2);
        check(IplPieceMap.voxelLabel(new IplPieceMap.Edge[]{nested, first}, 0, 0, 0, 0) == 2,
            "nested crossings are chronological, not node order");
        check(IplPieceMap.voxelLabel(new IplPieceMap.Edge[]{edge(0, 2, 0, 2), first}, 0, 0, 0, 0) == 1,
            "earliest sibling crossing wins");
        Random random = new Random(0x060);
        for (int i = 0; i < 5000; i++) {
            double before = -1 - random.nextDouble() * 1000, now = 2 + random.nextDouble() * 1000;
            IplPieceMap.Edge[] edges = {edge(0, 1, before, now)};
            check(IplPieceMap.voxelLabel(edges, 0, 0, 0, 0) == 1, "random forward crossing");
            check(IplPieceMap.voxelLabel(edges, 0, 2, 0, 0) == 0, "random finite miss");
            check(IplPieceMap.voxelLabel(new IplPieceMap.Edge[]{edge(0, 1, now, before)}, 0, 0, 0, 1) == 0,
                "random reverse crossing");
        }
        map.setEdges(split);
        map.setLabel(-5, 2, 0, 1);
        check(map.has(1), "piece count");
        long key = SectionPos.asLong(-1, 0, 0);
        check(IplPieceMap.contains(map.present(key), 1), "present set");
        IplPieceMap copy = new IplPieceMap();
        copy.decode(map.encode(null));
        check(copy.label(-5, 2, 0) == 1 && copy.edges().length == 1, "full codec includes reference aperture");
        check(copy.edges()[0].aperture.equals(split[0].aperture), "exact aperture codec roundtrip");
        map.drainDirty(); map.relabel(l -> 0);
        copy.decode(map.encode(map.drainDirty()));
        check(copy.isEmpty() && !copy.has(1), "delta removes empty sections");
        map.setLabel(5, 5, 5, 3); map.translate(2, -1);
        check(map.label(37, 5, -11) == 3 && map.label(5, 5, 5) == 0, "plot translation");
        check(map.edges()[0].aperture.ox() == 32.2 && map.edges()[0].reference.oz() == -16,
            "plot translation moves both aperture and reference geometry");
        IplPieceMap geometryOnly = new IplPieceMap();
        geometryOnly.setEdges(split); geometryOnly.translate(-1, 2);
        check(geometryOnly.isEmpty() && geometryOnly.edges()[0].reference.ox() == -15.8,
            "geometry translates even before a voxel centre has crossed");
        geometryOnly.clear();
        check(geometryOnly.edges().length == 0, "clear drops stale aperture geometry");
        check(IplApertureSweep.boxMayIntersect(aperture(-1000), aperture(1000), 0, 0, 0, 16, 1),
            "section broad phase includes the entire high-speed observed sweep");
        check(!IplApertureSweep.boxMayIntersect(aperture(-1000), aperture(1000), 0, 16, 0, 16, 1),
            "section broad phase remains finite laterally at high speed");
        check(IplPieceMap.voxelLabel(new IplPieceMap.Edge[]{edge(0, 1, 0, 1), edge(1, 2, 0, 1)},
            0, 0, 0, 0) == 1, "coincident crossings cannot bounce material twice at one instant");
        check(IplPieceMap.zoneOfVoxel(new IplPieceMap.Edge[]{edge(0, 1, 0, 1000)}, 0, 0, 0, 0) < 0,
            "large observed motion transports whole blocks, not a predictive split slab");

        // --- Contraption rotational frame codec & plot translation ---
        UUID cid = UUID.fromString("11111111-2222-3333-4444-555555555555");
        BlockPos tipBlock = new BlockPos(10, 0, 0);
        IplPieceMap cmap = new IplPieceMap();
        cmap.addContraption(cid, new long[]{tipBlock.asLong()}, 2);
        double[] frame0 = zRotatedFrame(Math.PI * 1.25);
        cmap.setContraptionFrame(cid, frame0);
        IplPieceMap ccopy = new IplPieceMap();
        ccopy.decode(cmap.encodeFull());
        check(ccopy.contraptionLabel(cid, tipBlock.asLong()) == 2, "contraption label codec roundtrip");
        double[] decodedFrame = ccopy.contraptionFrame(cid);
        check(decodedFrame != null && decodedFrame.length == IplContraptionShape.FRAME_LEN,
            "19-double rotational contraption frame codec roundtrip");
        check(Math.abs(decodedFrame[18] - Math.PI * 1.25) < 1e-12, "unwrapped cumulative radians preserved");
        ccopy.translate(3, -2);
        double[] translatedFrame = ccopy.contraptionFrame(cid);
        check(Math.abs(translatedFrame[0] - (frame0[0] + 48.0)) < 1e-12
            && Math.abs(translatedFrame[2] - (frame0[2] - 32.0)) < 1e-12
            && Math.abs(translatedFrame[12] - (frame0[12] + 48.0)) < 1e-12
            && Math.abs(translatedFrame[14] - (frame0[14] - 32.0)) < 1e-12,
            "plot translation shifts both contraption origin and rotation pivot");

        // --- Rotational arc sweep vs straight chord ---
        Entity dummy = new Entity();
        double[] fMinus45 = zRotatedFrame(-Math.PI / 4.0);
        double[] fPlus45 = zRotatedFrame(Math.PI / 4.0);
        IplContraptionShape shapePlus45 = IplContraptionShape.of(dummy, 0.5, 0.5, 0.5,
            new BlockPos[]{tipBlock}, fPlus45, true);

        // Portal on the true outer arc at angle 0: origin (10.5, 0.5, 0.5), entry side y < 0.5 (normal = -Y).
        // Straight chord from -45 deg to +45 deg passes at x = 7.571 (misses halfW=1.0), arc hits x = 10.5!
        IplPieceMap.Aperture outerArcPortal = new IplPieceMap.Aperture(
            10.5, 0.5, 0.5,
            0.0, -1.0, 0.0,
            1.0, 0.0, 0.0, 1.0,
            0.0, 0.0, 1.0, 1.0
        );
        IplPieceMap.Edge[] outerEdges = {new IplPieceMap.Edge(0, 1, outerArcPortal, outerArcPortal)};
        IplContraptionShape.Split outerSplit = shapePlus45.split(outerEdges, null, fMinus45);
        check(outerSplit.pieces()[0] == 1, "circular arc sweep catches outer-arc portal missed by straight chord");

        // Portal on the inner chord at (7.571, 0.5, 0.5): straight chord would hit dead-centre, arc swings outside!
        IplPieceMap.Aperture innerChordPortal = new IplPieceMap.Aperture(
            0.5 + 10.0 * Math.cos(Math.PI / 4.0), 0.5, 0.5,
            0.0, -1.0, 0.0,
            1.0, 0.0, 0.0, 1.0,
            0.0, 0.0, 1.0, 1.0
        );
        IplPieceMap.Edge[] innerEdges = {new IplPieceMap.Edge(0, 1, innerChordPortal, innerChordPortal)};
        IplContraptionShape.Split innerSplit = shapePlus45.split(innerEdges, null, fMinus45);
        check(innerSplit.pieces()[0] == 0, "circular arc sweep rejects inner-chord portal that straight chord would hit");

        // Multi-quadrant fast rotation (+270 deg unwrapped from -45 deg to +225 deg):
        // shortest-arc (-90 deg) would go backwards and miss outerArcPortal at 0 deg; unwrapped spin crosses it!
        double[] fPlus225 = zRotatedFrame(-Math.PI / 4.0 + 1.5 * Math.PI);
        IplContraptionShape shapePlus225 = IplContraptionShape.of(dummy, 0.5, 0.5, 0.5,
            new BlockPos[]{tipBlock}, fPlus225, true);
        IplContraptionShape.Split multiQuadSplit = shapePlus225.split(outerEdges, null, fMinus45);
        check(multiQuadSplit.pieces()[0] == 1, "unwrapped multi-quadrant spin sweeps in true rotation direction");

        // Active contraption blocks: one native in front, one split in aperture, one behind plane outside frame.
        double[] identityFrame = zRotatedFrame(0.0);
        IplPieceMap.Aperture doorway = new IplPieceMap.Aperture(
            1.2, 0.5, 0.5,
            1.0, 0.0, 0.0,
            0.0, 1.0, 0.0, 1.0,
            0.0, 0.0, 1.0, 1.0
        );
        IplContraptionShape multiBlock = IplContraptionShape.of(dummy, 0.5, 0.5, 0.5,
            new BlockPos[]{
                new BlockPos(3, 0, 0), // x=3.5: in front of doorway (native whole)
                new BlockPos(1, 0, 0), // x=1.5: inside split slab of doorway (native, split across edge 0)
                new BlockPos(0, 4, 0)  // x=0.5, y=4.5: behind plane x=1.2, but outside frame halfW=1.0 (stays native whole!)
            }, identityFrame, false);
        IplContraptionShape.Split doorwaySplit = multiBlock.split(
            new IplPieceMap.Edge[]{new IplPieceMap.Edge(0, 1, doorway, doorway)}, null, identityFrame);
        check(doorwaySplit.pieces()[0] == 0 && doorwaySplit.acrossEdge()[0] < 0, "front contraption block whole native");
        check(doorwaySplit.pieces()[1] == 0 && doorwaySplit.acrossEdge()[1] == 0 && doorwaySplit.holds(1, 1),
            "aperture contraption block split across edge");
        check(doorwaySplit.pieces()[2] == 0 && doorwaySplit.acrossEdge()[2] < 0 && !doorwaySplit.holds(2, 1),
            "contraption block around freestanding frame stays whole native");

        System.out.println("PASS: " + checks + " piece-map and rotational-contraption assertions");
    }
}
