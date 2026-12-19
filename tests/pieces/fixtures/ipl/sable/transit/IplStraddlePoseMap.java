package ipl.sable.transit;

public final class IplStraddlePoseMap {
    private IplStraddlePoseMap() {}

    public record LocalHalfSpace(double px, double py, double pz, double nx, double ny, double nz) {
        public double signedDistance(double x, double y, double z) {
            return (x - px) * nx + (y - py) * ny + (z - pz) * nz;
        }
    }
}
