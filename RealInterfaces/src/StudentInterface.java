public interface StudentInterface {
    //TODO 4: add result() and fee() as abstract methods
    double result();
    double fee();

    //TODO 9: Override fee() method to print the message
    // the student has paid the specified fee as the argument
    double fee(double fee);
}
