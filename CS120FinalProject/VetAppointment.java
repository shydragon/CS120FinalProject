public class VetAppointment {
    private Cat patient;
    private String date;
    private String time;
    private String vet;
    private String reason;
    private StringBuilder notes = new StringBuilder();

    public VetAppointment(){}

    public VetAppointment(Cat patient, String date, String time, String vet, String reason){
        this.patient = patient;
        this.date = date;
        this.time = time;
        this.vet = vet;
        this.reason = reason;
    }

    public Cat getPatient(){
        return patient;
    }

    public String getDate(){
        return date;
    }

    public String getTime(){
        return time;
    }

    public String getVet(){
        return vet;
    }

    public String getReason(){
        return reason;
    }

    public StringBuilder getNotes(){
        return notes;
    }

    public String toStringNotes(){
        String notesString = String.format("%s", getNotes());
        return notesString;
    }

    public void printInfo(){
        System.out.printf("%s's appointment:%n   Date: %s%n   Time: %s%n   Vet: %s%n   Reason: %s%n", getPatient().getName(), getDate(), getTime(), getVet(), getReason());
        if(!toStringNotes().equals("")){
            System.out.println(notes);
        }
    }
}
