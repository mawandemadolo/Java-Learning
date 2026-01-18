import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Date dobOfStudent = new Date(105, 0, 1); //dob of student
        Date dobOfTeacher = new Date(95, 9, 10); //dob of teacher
        Date dobOfAppointment = new Date(124, 3, 1); //dateOfAppointment of teacher

        Teacher teacher = new Teacher("Madhavan", dobOfTeacher, dobOfAppointment, "Electronics", "MTech", 50000);
        Student student = new Student("Belinda", dobOfStudent, teacher, "Electronics");
        teacher.setSalary(50000);

        teacher.getDetails();
        student.getDetails();

    }
}