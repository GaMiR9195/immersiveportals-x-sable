package ipl.sable.duck;

import dev.ryanhcode.sable.sublevel.ServerSubLevel;

import java.util.Collection;
import java.util.UUID;

/** Immediate full-sync bootstrap for a cross-dimension successor moved after destination tracking ticked. */
public interface IplTrackingSystemControl {

    void ipl$flushMovedSubLevel(ServerSubLevel moved, Collection<UUID> priorTrackers);
}
