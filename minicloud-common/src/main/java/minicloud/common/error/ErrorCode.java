package minicloud.common.error;

public enum ErrorCode {
    VALIDATION(400),
    UNKNOWN_USER(401),
    QUOTA_EXCEEDED(403),
    NOT_FOUND(404),
    NO_CAPACITY(409),
    INVALID_STATE(409),
    NODE_ERROR(502);

    private final int httpStatus;

    ErrorCode(int httpStatus) {
        this.httpStatus = httpStatus;
    }

    public int httpStatus() {
        return httpStatus;
    }
}