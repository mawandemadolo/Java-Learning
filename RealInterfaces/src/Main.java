public class Main {
    public static void main(String[] args) {
        //TODO 15: instantiate Student class
        Student student = new Student("John", 20, "Maths", 75);
        student.getDetails();

        //TODO 16: call result() and fee() methods
        student.result();

        //TODO 17: declare object of Employee class
        Employee employee = new Employee("John", 20, 10000);
        employee.getdetails();

        //TODO 18: call computeSalary() and computeTax() methods
        System.out.println("Salary: " + employee.computeSalary());

    }
}