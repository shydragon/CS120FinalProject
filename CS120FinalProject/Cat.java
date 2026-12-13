import java.util.ArrayList;

public class Cat {
    protected String name;
    protected int age;
    protected char sex; //'M' for male, 'F' for female
    protected String description;
    protected boolean isFixed = false;
    protected boolean isVaxed = false;
    protected StringBuilder notes = new StringBuilder(); //I used a StringBuilder here so that notes can be changed and added to
    protected VetAppointment appointment = new VetAppointment();
    protected ArrayList<Kitten> kittens = new ArrayList<>();

    public Cat(){}

    public Cat(String name, int age, char sex, String description){
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.description = description;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public char getSex(){
        return sex;
    }

    public String getDescription(){
        return description;
    }

    public boolean getIsFixed(){
        return isFixed;
    }

    public void setIsFixed(boolean isFixed){
        this.isFixed = isFixed;
    }

    public boolean getIsVaxed(){
        return isVaxed;
    }

    public void setIsVaxed(boolean isVaxed){
        this.isVaxed = isVaxed;
    }

    public StringBuilder getNotes(){
        return notes;
    }

    public String toStringNotes(){ // Converts notes StringBuilder to String
        String notesString = String.format("%s", getNotes());
        return notesString;
    }

    public VetAppointment getAppointment(){
        return appointment;
    }

    public void setAppointment(VetAppointment appointment){
        this.appointment = appointment;
    }

    public ArrayList<Kitten> getKittens(){
        return kittens;
    }

    public String toStringAge(){ // Cat age is measured in years, Kitten age is measured in weeks, so this code can't be reused in Kitten subclass
        String ageString;
        if(getAge()==1){
            ageString = "1 year";
        }
        else{
            ageString = String.format("%d years", getAge());
        }
        return ageString;
    }
    
    public String toStringInfoSansAge(){ // This code can be reused in Kitten subclass
        String fixed = String.format("%s",getIsFixed()? "is fixed" : "is not fixed");
        String vaxed = String.format("%s",getIsVaxed()? "is vaccinated" : "is not vaccinated");
        String s = String.format("   Sex: %s%n   Description: %s%n   %s %s%n   %s %s%n", getSex(), getDescription(), getName(), fixed, getName(), vaxed);
        return s;
    }

    public String toStringAppointment(){
        String appointmentString;
        if(getAppointment().getDate() == null){ // If a cat has no appointment (and therefore no appointment date), returns an empty string
            appointmentString = "";
        }
        else{
            appointmentString = String.format("%s has an appointment on %s at %s with %s%nReason: %s", getName(), getAppointment().getDate(), getAppointment().getTime(), getAppointment().getVet(), getAppointment().getReason());
        }
        return appointmentString;
    }

    public void printOther(){ // Not every cat will have kittens, notes, or vet appointments, so this method only prints something if that data is not empty
        if(!(getKittens().size() == 0)){
            System.out.printf("%s has kittens:%n", getName());
            for(Kitten kitten : getKittens()){
                System.out.printf("   %s%n",kitten.getName());
            }
        }
        if(!toStringNotes().equals("")){
            System.out.println(getNotes());
        }
        if(!toStringAppointment().equals("")){
            System.out.println(toStringAppointment());
        }
        if(!getAppointment().toStringNotes().equals("")){
            System.out.println(getAppointment().getNotes());
        }
    }

    public void printInfo(){
        System.out.printf("%s:%n   Age: %s%n%s", getName(), toStringAge(), toStringInfoSansAge());
        printOther();
    }
    

}
