package minicloud.common.model;

import java.io.Serializable;

public record VmInfo(String id, VmSpec spec, String nodeId, String ownerId,
                     VmState state, String containerId) implements Serializable {

    public VmInfo {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID cannot be null or blank");
        if (spec == null)
            throw new IllegalArgumentException("Spec cannot be null");
        if (nodeId == null || nodeId.isBlank())
            throw new IllegalArgumentException("Node ID cannot be null or blank");
        if (ownerId == null || ownerId.isBlank())
            throw new IllegalArgumentException("Owner ID cannot be null or blank");
        if (state == null)
            throw new IllegalArgumentException("State cannot be null");
        // containerId peut être null : le conteneur n'existe pas encore en PENDING
    }

    public VmInfo withState(VmState newState) {
        return new VmInfo(id, spec, nodeId, ownerId, newState, containerId);
    }

    public VmInfo withContainer(String newContainerId) {
        return new VmInfo(id, spec, nodeId, ownerId, state, newContainerId);
    }
}