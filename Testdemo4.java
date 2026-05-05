package com.javaintroduction;

public class Testdemo4 {
	
	static void method1() {
		System.out.println("method1 called");
		 Testdemo4 t = new Testdemo4();
	     t.method2();
}
	
	void method2() {
		System.out.println("method2 called");
		method3();
		method4();
		
	}
	
	void method3(){
		System.out.println("method3 called");
	}
	
	static void method4() {
		System.out.println("method4 called ");
		
	}
	
	
	

	public static void main(String[] args) {
	 System.out.println("main method started");
	
	 method1();
	 
	 System.out.println("main method ended");
	 


	}

}
