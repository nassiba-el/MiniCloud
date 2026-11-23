package minicloud.common.model;


public enum VmState {
    PENDING,RUNNING,STOPPED,FAILED,LOST;

    public boolean isActive() {
        return this == RUNNING || this == PENDING;
    }

}