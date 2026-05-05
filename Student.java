//TASK
//create a class student
//--declare fields
//--take fields with data types up to long
//--create instance method 
//--assign data for fields in show method and print fields
//--create object in main method and call method


package com.javaintroduction;

public class Student {
 byte stu_age;
 short stu_rollno;
 int stu_yoj;
 long stu_phno;
 
  void show() {
	 byte stu_age=14;
	 short stu_rollno=101;
	 int stu_yoj=2026;
	 long stu_phno=7541290357L;
	 System.out.println("Student's age : " + stu_age);
	 System.out.println("Student's roll number : " + stu_rollno);
	 System.out.println("Student's year of joining : " + stu_yoj);
	 System.out.println("Student's phone number : " + stu_phno);
	 
 }
 
 
      
	public static void main(String[] args) {
		Student s = new Student();
		s.show();

	}

}
