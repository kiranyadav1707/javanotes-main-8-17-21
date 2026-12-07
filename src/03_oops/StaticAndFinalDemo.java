public class StaticAndFinalDemo {
    static class Student {
        static int count = 0;                       // shared by all students
        static final String UNIVERSITY = "JNTU";    // constant
        static { System.out.println("Student class loaded"); }   // static block
        final int rollNo;
        String name;
        Student(String name) { this.name = name; this.rollNo = ++count; }
        static void showTotal() { System.out.println("Total students: " + count); }
    }
    public static void main(String[] args) {
        new Student("Asha"); new Student("Ravi");
        Student s3 = new Student("Meena");
        System.out.println(s3.name + " roll=" + s3.rollNo + " " + Student.UNIVERSITY);
        Student.showTotal();
        // s3.rollNo = 9;   <- error: final
    }
}
