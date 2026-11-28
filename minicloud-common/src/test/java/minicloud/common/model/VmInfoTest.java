package minicloud.common.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VmInfoTest {

    private final VmSpec spec = new VmSpec("web1", "nginx", 1, 256);

    @Test
    void pendingVmWithoutContainerIsAccepted() {
        assertDoesNotThrow(() ->
                new VmInfo("vm-1", spec, "node-1", "alice", VmState.PENDING, null));
    }

    @Test
    void nullIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                new VmInfo(null, spec, "node-1", "alice", VmState.PENDING, null));
    }

    @Test
    void nullSpecIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                new VmInfo("vm-1", null, "node-1", "alice", VmState.PENDING, null));
    }

    @Test
    void nullStateIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                new VmInfo("vm-1", spec, "node-1", "alice", null, null));
    }

    @Test
    void withStateReturnsACopyAndKeepsTheOriginal() {
        VmInfo original = new VmInfo("vm-1", spec, "node-1", "alice", VmState.PENDING, null);

        VmInfo copy = original.withState(VmState.RUNNING);

        assertEquals(VmState.RUNNING, copy.state());
        assertEquals(VmState.PENDING, original.state());
        assertEquals("vm-1", copy.id());
    }

    @Test
    void withContainerReturnsACopyAndKeepsTheOriginal() {
        VmInfo original = new VmInfo("vm-1", spec, "node-1", "alice", VmState.PENDING, null);

        VmInfo copy = original.withContainer("abc123");

        assertEquals("abc123", copy.containerId());
        assertNull(original.containerId());
    }
}