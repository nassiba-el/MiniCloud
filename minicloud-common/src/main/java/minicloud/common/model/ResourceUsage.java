package minicloud.common.model;

import java.io.Serializable;

public record ResourceUsage(int vms, int cpu, int memMb) implements Serializable {

    public static final ResourceUsage ZERO = new ResourceUsage(0, 0, 0);

    public ResourceUsage {
        if (vms < 0)
            throw new IllegalArgumentException("Number of VMs cannot be negative");
        if (cpu < 0)
            throw new IllegalArgumentException("CPU usage cannot be negative");
        if (memMb < 0)
            throw new IllegalArgumentException("Memory usage cannot be negative");
    }
}