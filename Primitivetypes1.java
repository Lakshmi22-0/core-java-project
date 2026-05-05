package com.javaintroduction;

public class Primitivetypes1 {
   
	byte b;
	byte b1 = (byte)145; //explicit type casting
	short s3 = b1;//implicit
	int i2 = (int)258;
    
	short s;
	short s1 = 32710;
	short s2 = 31344;
	byte b2 = (byte)s2;//explicit
	
	int i;
	int i1 = s1; //implicit
	long l2 = s2;
	byte b3 = (byte)s1;//explicit
	
	long l;
	long l1 = 1731580632;
	long l3 = i1;//implicit
	


	public static void main(String[] args) {
		Primitivetypes1 p = new Primitivetypes1();
		System.out.println("**byte values**");
		System.out.println("byte value : " + p.b);
		System.out.println("byte value b1 : " + p.b1);
		System.out.println("byte value b2 : " + p.s2);
		System.out.println("byte value b3 : " + p.s1);
		
		System.out.println(" ");
		System.out.println("**short values**");
		System.out.println("short value : " + p.s);
		System.out.println("short value s1 : " + p.s1);
		System.out.println("short value s2 : " + p.s2);
		System.out.println("short value s3 : " + p.b1);
		
		System.out.println(" ");
		System.out.println("**int values**");
		System.out.println("int value : " + p.i);
		System.out.println("int value i1 : " + p.s1);
		System.out.println("int value i2 : " + p.i2);
		
		System.out.println(" ");
		System.out.println("**long values**");
		System.out.println("long value : " + p.l);
		System.out.println("long value l1 : " + p.l1);
		System.out.println("long value l2 : " + p.s2);
		System.out.println("long value l3 : " + p.s1);
	}

}




//byte range -128 to 127 = 1 byte-8 bits
//short range -32768 to 32767 = 2 bytes-16 bits
//int range -2147483648 to 2147483647 = 4 bytes-32 bits
//long range 2^63 = 8 bytes-64 bits

//see from RHS side 

//type casting-converting one primitive data type to another.
//two types: i)Implicit type casting
//             -converting low level data to high level data
//           ii)Explicit type casting
//            -converting high level data to low level data   
//