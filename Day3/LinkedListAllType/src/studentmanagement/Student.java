package studentmanagement;

public class Student {
 int rollno;	 
  String name;
  int age;
  String  gender;
  Student next;
  
 public Student(int rollno, String name, int age,  String  gender) {
	super();
	this.rollno = rollno;
	this.name = name;
	this.age = age;
	this.gender = gender;
	this.next= null;
 }

 @Override
 public String toString() {
	return "Student [rollno=" + rollno + ", name=" + name + ", age=" + age + ", gender=" + gender 
			+ "]";
 }
 
 
}
