package schoolsystem;

public class Teacher extends Person {
    String department;
    Course[] courses; 

    public Teacher(String name, int age, String gender, String department) {
        super(name, age, gender);
        this.department = department;
    }

    public void assignCourses(Course[] courses) {
        this.courses = courses;
    }

    public void displayTeacher() {
        System.out.println("------------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);

        if (courses != null) {
            System.out.println("Courses:");
            for (Course c : courses) {
            	System.out.println(" - [" + c.courseCode + "] " + c.courseName);
            }
        }
    }
}
