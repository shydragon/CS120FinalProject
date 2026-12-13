public class Kitten extends Cat {
    private Cat mother;

    public Kitten(String name, int age, char sex, String description, Cat mother){
        super(name, age, sex, description);
        this.mother = mother;
    }

    public Kitten(String name, int age, char sex, String description){ // Alternate constructor for kitten with unknown mother
        super(name, age, sex, description);
        this.mother = new Cat();
    }

    public Cat getMother(){
        return mother;
    }

    public String toStringAge(){
        String ageString;
        if(getAge()==1){
            ageString = "1 week";
        }
        else{
            ageString = String.format("%d weeks", getAge());
        }
        if(getAge()==0){
            ageString = "newborn";
        }
        return ageString;
    }

    public String toStringLitterSize(){
        String litterSize;
        if(getMother().getKittens().size() <= 1){
            litterSize = "Only kitten";
        }
        else{
            litterSize = String.format("One of %d kittens", getMother().getKittens().size());
        }
        return litterSize;
    }

    public String toStringMother(){
        String motherString;
        if(getMother().getName() == null){
            motherString = "Orphan kitten";
        }
        else{
            motherString = String.format("Mother: %s", getMother().getName());
        }
        return motherString;
    }

    public void printInfo(){
        System.out.printf("%s:%n   Age: %s%n   %s%n   %s%n%s", getName(), toStringAge(), toStringMother(), toStringLitterSize(), toStringInfoSansAge());
        printOther();
    }
  
}
