import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main{
    void readNumbersFromFile() {
        try {
            Scanner fileScanner = new Scanner(new File("src/numbers.txt"));
            int firstNumber = fileScanner.nextInt();
            int secondNumber = fileScanner.nextInt();
        } catch (FileNotFoundException fileNotFoundException) {
            System.err.println(fileNotFoundException.getMessage());
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.readNumbersFromFile();
    }
}
