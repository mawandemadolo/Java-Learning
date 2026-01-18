class Student extends Person implements StudentInterface {
    //TODO 5: add subject and marks attributes
    String subject;
    int marks;


    public Student(String name, int age, String subject, int marks) {
        //TODO 6: complete the constructor code
        super(name, age);
        this.subject = subject;
        this.marks = marks;
    }

//TODO 7: override getDetails() method to Insert print statements for subject and marks attributes
    void getDetails() {
        super.getdetails();
        System.out.println("Subject: " + subject + " Marks: " + marks);
    }


//TODO 8: override result(0 method print Pass if marks>50, fail otherwise
    @Override
    public double result() {
        if (marks > 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
        return 0;
    }

//TODO 9: Override fee() method to print the message
// the student has paid the specified fee as the argument
    @Override
    public double fee() {
        return 0;
    }

    @Override
    public double fee(double fee) {
        System.out.println("The student has paid " + fee);
        return 0;
    }

}
