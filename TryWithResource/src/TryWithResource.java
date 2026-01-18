import java.io.FileInputStream;
import java.io.IOException;

void main() {
    try (FileInputStream fis = new FileInputStream("/Users/madolo/Developer/Backend/JavaProjects/TryWithResource/dummy.txt")) {

        int content;
        while ((content = fis.read()) != -1) {
            System.out.print((char) content);
        }

    } catch (IOException e) {
        System.out.println("\n" + e.getMessage());
    }
}