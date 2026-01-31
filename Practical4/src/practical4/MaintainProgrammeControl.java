package practical4;

public class MaintainProgrammeControl {

    private ProgrammeDA progDA;

    public MaintainProgrammeControl() {
        progDA = new ProgrammeDA();
    }

    public Programme selectRecord(String code) {
        return progDA.getRecord(code);
    }
    
    public boolean addRecord(String code, String name, String faculty) {
        return progDA.addRecord(code, name, faculty);
    }
    
    public boolean deleteRecord(String code) {
        return progDA.deleteRecord(code);
    }
    
    public boolean updateRecord(String code, String name, String faculty) {
        return progDA.updateRecord(code, name, faculty);
    }
}
