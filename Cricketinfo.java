package com.javaintroduction;

public class Cricketinfo {
  
	//declaration
	//instance
	 String cricketerName;
	 int jerseyNo;
	 
	 //static
	 static String countryName;//null
	 static int countryID;//0

	public static void main(String[] args) {
		System.out.println("Cricket Information");
		
				
		//to access instance data in static we need to create a object//
		//creating an object//
		//LHS= RHS//
		//LHS is a class name(cricketer) with object reference variable
		//RHS is a new keyword to create object in java with constructor calling();
		//constructor-same name with your class name with ()
		System.out.println("***Object1 info");
		Cricketinfo msd =  new Cricketinfo(); 
		msd.jerseyNo = 7;
		msd.cricketerName = "Dhoni";
		
		//initialization
		countryID = 91;
		countryName = "India";

		
		//accessing the static data
		System.out.println("countryName: " + countryName);
		System.out.println("countryID: " + countryID);
		
		
		
//accessing the instance data with object reference variable
		
        System.out.println("jerseyNo: " + msd.jerseyNo);
        System.out.println("cricketerName: " +msd.cricketerName);
        
		
		System.out.println("***Object2 info");
		Cricketinfo virat =  new Cricketinfo(); 
		virat.jerseyNo = 18;
		virat.cricketerName = "Virat";
		System.out.println("countryName: " + countryName);
		System.out.println("countryID: " + countryID);
		System.out.println("jerseyNo: " + virat.jerseyNo);
        System.out.println("cricketerName: " + virat.cricketerName);
        
        
        
        System.out.println("****Object3 info");
        Cricketinfo  tilak = new Cricketinfo();
        tilak.jerseyNo = 72;
        tilak.cricketerName = "Tilak Varma";	
        System.out.println("countryName: " + countryName);
        System.out.println("countryID: " + countryID);
        System.out.println("jerseyNo: " + tilak.jerseyNo);
        System.out.println("cricketerName: " + tilak.cricketerName);
		
        
        System.out.println("****Object4 info");
        Cricketinfo  rohit = new Cricketinfo();
        rohit.jerseyNo = 45;
        rohit.cricketerName = "Rohit Sharma";
        System.out.println("countryName: " + countryName);
        System.out.println("countryID: " + countryID);
        System.out.println("jerseyNo: " + rohit.jerseyNo);
        System.out.println("cricketerName: " + rohit.cricketerName);
		
		//accessing instance data without object
		
		//accessing the instance data with object reference variable
		
                
		
		
		
	}

}
