import java.io.*;
import java.util.Scanner;

public class Main {
    //TODO 3: add a static method here. Use textFileWrite() as name, it won't return any value.
    //Inside the method, declare an object of Person class and use the toString() method to obtain
    //the string representation
    public static void textFileWrite() {
        Person person = new Person("John", 25, 70.5);
        String personString = person.toString();
    }

    //TODO 4: create object of FileWriter class, it points to file1.txt
    //call the write() method of FileWriter to save the data of the Person object in the file
    public static void textFileWrite2() throws IOException {
        Person person = new Person("John", 25, 70.5);
        String personString = person.toString();
        FileWriter fileWriter = new FileWriter("file1.txt");
        fileWriter.write(personString);
        fileWriter.close();
    }

    //TODO 5: put the file writing code in try block, and catch the IO exception
    public static void textFileWrite3() {
        try {
            Person person = new Person("John", 25, 70.5);
            String personString = person.toString();
            FileWriter fileWriter = new FileWriter("file1.txt");
            fileWriter.write(personString);
            fileWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

//TODO 6: Define printWrite() method, a static method that doesn’t return any data.
//TODO 7: Take inputs from the user with Scanner class, for name, age and weight.
//  Instantiate Person object with the inputs
//TODO 8: Declare object of PrintWriter class, which refers to file2.txt file in the current folder.
//   Call its println() method, to write the object string returned by toString() method
//TODO 9: Put the code in try catch block for IOException
    public static void printWrite() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter weight: ");
        double weight = scanner.nextDouble();
        scanner.nextLine();
        Person person = new Person(name, age, weight);
        try {
            PrintWriter printWriter = new PrintWriter("file2.txt");
            printWriter.println(person.toString());
            printWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

//TODO 10: Declare a byte array to store a list of numbers.
//TODO 11: Open a FileOutputStream object, pointing towards file3.txt file
//TODO 12: call the write() method of FileOutputStream object to print each element in the array.
// Use for loop for the purpose
//TODO 13: Place all the file activity inside the try-catch block.
    public static void binaryFileWrite() throws Exception {
        byte[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        FileOutputStream fileOutputStream = new FileOutputStream("file3.txt");
        for (byte number : numbers) {
            fileOutputStream.write(number);
        }
        fileOutputStream.close();
    }

//TODO 14: Declare an object of DataOutputStream class.
// Use object of FileOutputStream class as argument to its constructor.
// The FileOutputStream object refers to file4.dat
//TODO 15: Use Scanner class to read name, age, and weight.
// Instantiate a Person object from the inputs.
//TODO 16: Call writeUTF(), writeInt(), and writeDouble() methods of DataOutputStream object
// to write respectively the name, age and weight attributes of the Person object.
//TODO 17: Place the entire file writing code in try-catch block
    public static void dataFileWrite() throws Exception {
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream("file4.dat"));
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter weight: ");
        double weight = scanner.nextDouble();
        scanner.nextLine();
        Person person = new Person(name, age, weight);
        dataOutputStream.writeUTF(person.toString());
        dataOutputStream.writeInt(age);
        dataOutputStream.writeDouble(weight);
        dataOutputStream.close();
    }

    public static void main(String[] args) throws Exception{
//TODO 18: call the static methods from main() method
        textFileWrite();
        textFileWrite2();
        textFileWrite3();

        printWrite();
        binaryFileWrite();
        dataFileWrite();

    }
}