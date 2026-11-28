package minicloud.common.model;

import org.junit.jupiter.api.Test;

import minicloud.common.error.ErrorCode;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ErrorCodeTest {

    @Test
    void noCapacityIs409() {
        assertEquals(409, ErrorCode.NO_CAPACITY.httpStatus());
    }

    @Test
    void nodeErrorIs502() {
        assertEquals(502, ErrorCode.NODE_ERROR.httpStatus());
    }
}