package minicloud.common.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ResourceUsageTest {

    @Test
    void validUsageIsAccepted() {
        assertDoesNotThrow(() -> new ResourceUsage(1, 2, 1024));
    }

    @Test
    void negativeVmsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new ResourceUsage(-1, 2, 1024));
    }

    @Test
    void negativeCpuIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new ResourceUsage(1, -2, 1024));
    }

    @Test
    void negativeMemoryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new ResourceUsage(1, 2, -1024));
    }

    @Test
    void allZeroIsAccepted() {
        assertDoesNotThrow(() -> new ResourceUsage(0, 0, 0));
    }

    @Test
    void zeroConstantHasAllFieldsAtZero() {
        assertEquals(0, ResourceUsage.ZERO.vms());
        assertEquals(0, ResourceUsage.ZERO.cpu());
        assertEquals(0, ResourceUsage.ZERO.memMb());
    }
}