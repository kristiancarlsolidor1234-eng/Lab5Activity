package schoolsystem;

public class Person {
  String name;
  int age;
  String gender;
   		static Student[] students = new Student[3];
   				
  public Person(String name, int age, String gender) {
	  this.name = name;
	  this.age = age;
	  this.gender = gender;
  }
   public void displayInfo() {
	   System.out.println("Basic Information");
	   for (int i=0; i < students.length; i++) {
		  
	   
	   System.out.println("Name: " + students[i].name);
	   System.out.println("Age: " + students[i].age);
	   System.out.println("Gender: " + students[i].gender);
	   }
   }
}
