//TASK
//write a java program to count number of objects created in a class, take count as variable
//-->A a = new A();
//-->B b = new B();

package com.javaintroduction;

public class Numbers {
	static int count=0;
	{
		count++;
	}

	public static void main(String[] args) {
		Numbers n = new Numbers();
		Numbers n1 = new Numbers();
		System.out.println(n.count);

	}

}
