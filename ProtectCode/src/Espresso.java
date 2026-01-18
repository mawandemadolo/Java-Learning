public class Espresso extends Coffee {

    int numberOfShots;

    // TODO 6: declare that the constructor throws a ArithmeticException
    public Espresso(String name, String roast, double price, int numberOfShots) {
        super(name, roast, price);
        this.price = price;
        this.name = name;
        this.roast = roast;

        // TODO 5: check whether at least 1 serving has been selected, if not, throw an exception with a message
        this.numberOfShots = numberOfShots;
        if (numberOfShots < 1) {
            throw new ArithmeticException("Invalid number of shots. Please try again.");
        }
    }

    public void printEspressoDetails() {
        System.out.println("You asked for " + numberOfShots + " servings!");
        System.out.println("Every serving of Espresso costs " + price + "$. Your total bill is " + (price * numberOfShots) + "$.");
    }
}
