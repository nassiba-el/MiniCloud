package minicloud.common.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NodeInfoTest {

    @Test
    void validInfoIsAccepted() {
        assertDoesNotThrow(() -> new NodeInfo("node1", "localhost", 4, 1024));
    }

    @Test
    void nullIdIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new NodeInfo(null, "localhost", 4, 1024));
    }

    @Test
    void blankIdIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new NodeInfo(" ", "localhost", 4, 1024));
    }

    @Test
    void blankHostIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new NodeInfo("node1", " ", 4, 1024));
    }

    @Test
    void cpuZeroIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new NodeInfo("node1", "localhost", 0, 1024));
    }

    @Test
    void negativeMemoryIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new NodeInfo("node1", "localhost", 4, -1024));
    }
}