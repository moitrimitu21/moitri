
public abstract class HospitalStaff implements MedicalService {
    protected String staffId;
    protected String name;
    protected String shiftSchedule;
    protected String assignedPatient;

    public HospitalStaff(String staffId, String name, String shiftSchedule) {
        this.staffId = staffId;
        this.name = name;
        this.shiftSchedule = shiftSchedule;
        this.assignedPatient = "None";
    }


@Override
    public void assignPatient(String patientName) {
        this.assignedPatient = patientName;
        System.out.println(name + " has been assigned to patient: " + patientName);
    }
}