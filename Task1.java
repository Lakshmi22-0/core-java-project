package com.javaintroduction;

public class Task1 {
  static void to() {
	  System.out.println("heyy!");
	  Task1 t = new Task1();
	  t.from();
	  t.with();
	  }
  
  void from() {
	  System.out.println("how are you?");
	  
  }
  
  void with(){
	  System.out.println("can i talk to you?");
  }
  
	public static void main(String[] args) {
		to();

	}

}
