package schoolsystem;

public class Main {
    public static void main(String[] args) {
        
        Student.students = new Student[3];

        Student.students[0] = new Student("Gan Anapol", 19, "Male", 1001);
        Student.students[1] = new Student("Jopay Dela Cruz", 20, "Male", 1002);
        Student.students[2] = new Student("Abra Lopez", 21, "Male", 1003);

        
        Student.displayStudent();
        
        Teacher teach1 = new Teacher ("Ana", 34, "Female", "Computer Science Dept.");
        Teacher teach2 = new Teacher ("Jake", 23, "Male", "Math Dept.");
        Teacher teach3 = new Teacher ("Elizabeth", 25, "Female", "PE Dept.");
        Course C1 = new Course("Biology", "GNED 05");
        Course C2 = new Course("Computer Programming 1", "COSC 33");
        Course C3 = new Course("Physical Education 1", "FITT 2");
        
        teach1.assignCourses(new Course[] { C1 });
        teach2.assignCourses(new Course[] { C2 });
        teach3.assignCourses(new Course[] { C3 });
        
        System.out.println("Teacher Information");
        teach1.displayTeacher();
        teach2.displayTeacher();
        teach3.displayTeacher();
    }
}
