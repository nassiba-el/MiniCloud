package minicloud.common.model;
import java.io.Serializable;

public record VmSpec(String name, String image, int cpu, int memoryMb)  implements Serializable {
    public VmSpec {
        // vérifications 
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or blank");
        if (image == null || image.isBlank())
            throw new IllegalArgumentException("Image cannot be null or blank");
        if (cpu <= 0)
            throw new IllegalArgumentException("CPU must be greater than 0");
        if (memoryMb <= 0)
            throw new IllegalArgumentException("Memory must be greater than 0");
    }
}
