package schoolsystem;



public class Student extends Person {
    int studentId;
    static Student[] students;

    public Student(String name, int age, String gender, int studentId) {
        super(name, age, gender);
        this.studentId = studentId;
    }

    static void displayStudent() {
    	 System.out.println("\nStudent Information");
    	for (int i = 0; i < students.length; i++) {
            
            System.out.println("Name: " + students[i].name);
            System.out.println("Age: " + students[i].age);
            System.out.println("Gender: " + students[i].gender);
            System.out.println("Student ID: " + students[i].studentId);
            System.out.println("-------------------------------------");
        }
    }

   
}
