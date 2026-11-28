package minicloud.common.model;
import java.io.Serializable;

public record NodeInfo (String id , String host , int cpuTotal , int memTotal) implements Serializable {
    public NodeInfo {
        // vérifications 
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID cannot be null or blank");
        if (host == null || host.isBlank())
            throw new IllegalArgumentException("Host cannot be null or blank");
        if (cpuTotal <= 0)
            throw new IllegalArgumentException("CPU must be greater than 0");
        if (memTotal <= 0)
            throw new IllegalArgumentException("Memory must be greater than 0");
    }
    
}
