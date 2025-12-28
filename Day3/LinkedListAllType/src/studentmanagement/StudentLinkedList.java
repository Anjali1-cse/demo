package studentmanagement;

import java.util.LinkedList;
import java.util.Scanner;

public class StudentLinkedList {
    Student root;
    public static void main(String[] args)
    {
        LinkedList<Student> StudentList=new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        //adding record

        Student s=new Student(1,"abcde",26,"male");
        StudentList.add(s);
        Student s1=new Student(2,"appu",16,"male");
        StudentList.add(s1);
        Student s2=new Student(3,"appi",6,"female");
        StudentList.add(s2);
        Student s3=new Student(4,"appa",56,"male");
        StudentList.add(s3);
        
        for(Student stu : StudentList) {
        	System.out.println(stu);
        }
        
        //searching:
        System.out.print("\nEnter roll number to search:");
        int roll=sc.nextInt();
        boolean flag=false;
        for (Student item:StudentList)
        {
            if(item.rollno==roll)
            {
                System.out.print("\nFound");
                System.out.print(item);
                flag=true;
            }
        }
        if(flag==false)//not found
            System.out.print("\n"+roll+" not found");
    }

    

}
