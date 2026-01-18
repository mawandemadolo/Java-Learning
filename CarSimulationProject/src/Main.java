import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Car myFirstCar = new Car();
        myFirstCar.make = "Toyota";
        myFirstCar.model = "Corolla";
        myFirstCar.color = "Black";
        myFirstCar.year = 2025;

        myFirstCar.getCarDetails();

        Car[] cars = new Car[5];

        Scanner scanner = new Scanner(System.in);

        for  (int index = 0; index < 5 ; index++) {
            cars[index] = new Car(); // create a new car object at current index

            // prompt the user for details
            System.out.println("Enter details for car " + (index + 1));

            // get user input and assign to 'make' of the car object at current index
            System.out.print("Make: ");
            cars[index].make = scanner.nextLine();

            // repeat for model, color, and year
            System.out.print("Model: ");
            cars[index].model = scanner.nextLine();
            System.out.print("Color: ");
            cars[index].color = scanner.nextLine();
            System.out.print("Year: ");
            cars[index].year = scanner.nextInt();


            // consume the newline character after nextInt()
            scanner.nextLine();
        }

        // call getCarDetails for each car object in the collection
        System.out.println("Your Car Collection");
        for (int index = 0; index < 5; index++) {
            String carDetails = cars[index].getCarDetails();
            System.out.println(carDetails);
        }
    }
}