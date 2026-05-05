package com.javaintroduction;

public class Testdemo3 {
	
	static void greet() {
		System.out.println("Hey!How are you?!");
		System.out.println(Thread.currentThread());
	}
	
	void hey(){
		System.out.println("Are you there?");
		System.out.println(Thread.currentThread());
	}
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
        System.out.println("main method ended");
        System.out.println(Thread.currentThread());
        greet();
        Testdemo3 t = new Testdemo3();
        t.hey();
        
	}

}

//thread and current thread are predefined classes
