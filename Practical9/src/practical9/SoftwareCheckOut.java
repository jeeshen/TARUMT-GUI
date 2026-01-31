package practical9;

import java.util.List;

public class SoftwareCheckOut {
    private String name;
    private String id;
    private String programme;
    private List<String> softwareList;
    
    public SoftwareCheckOut(String name, String id, String programme, List<String> softwareList) {
        this.name = name;
        this.id = id;
        this.programme = programme;
        this.softwareList = softwareList;
    }
    
    public String getName() {
        return name;
    }
    
    public String getId() {
        return id;
    }
    
    public String getProgramme() {
        return programme;
    }
    
    public List<String> getSoftwareList() {
        return softwareList;
    }
}
