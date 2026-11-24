package minicloud.common.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VmSpecTest {

    @Test
    void validSpecIsAccepted() {
        assertDoesNotThrow(() -> new VmSpec("web1", "nginx", 1, 256));
    }

    @Test
    void nullNameIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new VmSpec(null, "nginx", 1, 256));
    }

    @Test
    void blankNameIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new VmSpec(" ", "nginx", 1, 256));
    }

    @Test
    void blankImageIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new VmSpec("web1", "", 1, 256));
    }

    @Test
    void cpuZeroIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new VmSpec("web1", "nginx", 0, 256));
    }

    @Test
    void negativeMemoryIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new VmSpec("web1", "nginx", 1, -1));
    }
}