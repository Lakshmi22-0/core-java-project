package com.javaintroduction;

public class Employee {
	
 //instance
  int eid;
  String ename;
  
  
 //static
  static int orgID = 888;
  static String orgName = "NMDC";
  

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Employee Information");

		System.out.println("**object1**");
		Employee emp1 =	new Employee();
		emp1.eid = 101;
		emp1.ename = "Tulasi";
		System.out.println("Organisation ID: " + orgID);
		System.out.println("Organisation Name: " + orgName);
		System.out.println("Employee ID: " + emp1.eid);
		System.out.println("Employee Name: " +emp1.ename);
		
		System.out.println("**object2**");
		Employee emp2 = new Employee();
		emp2.eid = 102;
		emp2.ename = "Lakshmi";
		System.out.println("Organisation ID: " + orgID);
		System.out.println("Organisation Name: " + orgName);
		System.out.println("Employee ID: " + emp2.eid);
		System.out.println("Employee Name: " + emp2.ename);
		
		System.out.println("**object3**");
		Employee emp3 = new Employee();
		emp3.eid = 103;
		emp3.ename = "Kalyan";
		System.out.println("Organisation ID: " + orgID);
		System.out.println("Organsation Name: " + orgName);
		System.out.println("Employee ID: " + emp3.eid);
		System.out.println("Employee Name: " + emp3.ename);
		
		System.out.println("**Object4**");
		Employee emp4 = new Employee();
		emp4.eid = 104;
		emp4.ename = "Sri";
		System.out.println("Organisation ID: " + orgID);
		System.out.println("Organisation Name: " + orgName);
		System.out.println("Employee ID: " + emp4.eid);
		System.out.println("Employee Name: " + emp4.ename);
		
		System.out.println("**Object5**");
		Employee emp5 = new Employee();
		emp5.eid = 105;
		emp5.ename = "Radha";
		System.out.println("Oraganisation ID: " + orgID);
		System.out.println("Organisation Name: " + orgName);
		System.out.println("Employee ID: " + emp5.eid);
		System.out.println("Employee Name: " + emp5.ename);
		
		
		
		
		
		
		
	}

}
