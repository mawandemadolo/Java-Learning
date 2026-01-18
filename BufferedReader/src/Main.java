import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;

public class Main{
    public static void main(String[] args) {
        File myTest = new File("src/myTestFile.txt");
        try (BufferedReader inputStream = new BufferedReader(new FileReader(myTest))) {
            int character;

            // inputStream.read():  This method reads the next character from the file
            // and returns it as an integer representing the character’s Unicode value.
            // (character = inputStream.read()) != -1: The loop continues as long as the
            // read() method does not return -1, which indicates the end of the file.
            while ((character = inputStream.read()) != -1) {
                System.out.print((char) character);
            }
        } catch (FileNotFoundException fileNotFoundException) {
            System.err.println("File Not Found!");
        } catch (IOException ioException) {
            System.err.println(ioException.getMessage());
        }
    }
}
