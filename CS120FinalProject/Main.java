import java.util.Scanner;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception {
        File file = new File("cats.txt");
        Scanner scnr = new Scanner(file);
        while(scnr.hasNextLine()){
            String line = scnr.nextLine();
            String[] parts = line.split(",");
            Cat cat = new Cat(parts[0], Integer.valueOf(parts[1]), parts[2].charAt(0), parts[3]);
            cat.printInfo();
        }
    }
}
