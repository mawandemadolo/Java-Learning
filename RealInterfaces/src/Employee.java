//TODO 10: Make the Employee class implement EmployeeInterface
class Employee implements EmployeeInterface {

    private final String name;
    private final int age;

    //TODO 11: declare basicPay as int attribute
    private int basicPay;

    Employee(String name, int age, int basic) {
        this.name = name;
        this.age=age;
        this.basicPay = basic;
    }
    @Override
    public double computeSalary() {

        //TODO 12: salary calculation logic goes here - basicPay+50 percent of basicPay
        double salary = 0;
        salary = basicPay + (basicPay * 0.5);
        return salary;
    }
    @Override
    public double computeTax() {
        double tax;
        //TODO 13: tax is 10 percent of basicPay
        tax = basicPay * 0.1;
        return tax;
    }
    //TODO 14: override getDetails() method to add print statements to print basicPay, salary and tax
    @Override
    public void getdetails() {
        System.out.println("Name: " + name + " Age: " + age);
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Salary: " + computeSalary());
        System.out.println("Tax: " + computeTax());
    }


}
