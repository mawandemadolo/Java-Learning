import java.util.Date;

class Teacher extends Employee{

    private String subject;
    private String qualification;

    public Teacher(String name, Date dob, Date dateOfAppointment, String subject, String qualification, int salary) {
        this.name = name;
        this.dob = dob;
        this.dateOfAppointment = dateOfAppointment;
        this.subject = subject;
        this.qualification = qualification;
        this.salary = salary;
    }

    @Override
    void getDetails() {
        System.out.println("Name of Teacher: " + this.name);
        System.out.println("Date of Birth: " + (this.dob.getDate()) + "-" + (this.dob.getMonth() + 1) + "-" + (this.dob.getYear() + 1900));
        System.out.println("Date of Appointment: " + (this.dateOfAppointment.getDate()) + "-" + (this.dateOfAppointment.getMonth() + 1) + "-" + (this.dateOfAppointment.getYear() + 1900));
        System.out.println("Subject: " + this.subject);
        System.out.println("Qualifications: " + this.qualification);
        System.out.println("Salary: " + this.getSalary());
    }

    @Override
    void setSalary(int sal) {
        this.salary = sal;
    }

    @Override
    int getSalary() {
        return this.salary;
    }

}
