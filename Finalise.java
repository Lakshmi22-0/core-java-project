 package com.javaintroduction;

public class Finalise {
  protected void finalize() {
	  System.out.println("Finalise method called");
  }
  public static void main(String[] args) {
		Finalise f = new Finalise();
		Finalise f1 = new Finalise();
		Finalise f2 = new Finalise();
	    f=null;
	    f1=null;
	    f2=null;
		System.gc();
		System.out.println("f : " + f);
		System.out.println("f1 : " + f1);
		System.out.println("f2 : " + f2);
		
	}

}


//nullify