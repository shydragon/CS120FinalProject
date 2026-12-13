public class Main {
    public static void main(String[] args) throws Exception {
        Cat tom = new Cat("Tom", 12, 'M', "Black shorthair with white belly");
        // Test cat who has notes and a vet appointment
        tom.setIsFixed(true);
        tom.setIsVaxed(true);
        tom.notes.append(String.format("Tom eats only canned food%n")); // I used String.format so that I can add line breaks to notes
        VetAppointment tomsAppointment = new VetAppointment(tom, "Dec 16", "2:30pm", "Dr. Jane Doe", "tooth extraction");
        tom.setAppointment(tomsAppointment);

        Cat skye = new Cat("Skye", 1, 'F', "Calico shorthair");
        // Test cat who has kittens
        skye.setIsVaxed(true);
        Kitten sunshine = new Kitten("Sunshine", 4, 'F', "Orange and white shorthair", skye);
        skye.kittens.add(sunshine);
        Kitten cloud = new Kitten("Cloud", 4, 'M', "Gray and white longhair", skye);
        skye.kittens.add(cloud);
        Kitten stormy = new Kitten("Stormy", 4, 'F', "Gray tabby shorthair with white paws", skye);
        skye.kittens.add(stormy);

        Kitten tiny = new Kitten("Tiny", 0, 'M', "Brown tabby shorthair");
        // Test kitten with no mother
        tiny.notes.append(String.format("Tiny is being fostered by volunteer John Smith%n"));

        // Try the following to demonstrate code:
        //tom.printInfo();
        //tomsAppointment.printInfo();
        //skye.printInfo();
        //stormy.printInfo();
        //tiny.printInfo();

    }
}
