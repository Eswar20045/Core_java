package com.corejava;

public class Assign1 {
	
	static void student1() {
		Assign1 a= new Assign1();
		a.student2();
		
		System.out.println("Stsudent 1 coming");
	}
	
	void student2() {
		student3();
		System.out.println("Student 2 is coming");
	}
	
	static void student3() {
		student5();
		System.out.println("studet 3 is coming");
	}
	
	void student4() {
		System.out.println("student 4 is coming");
	}
	
	static void student5() {
		Assign1 b= new Assign1();
		b.student4();
		System.out.println("student 5 is coming");
	}

	public static void main(String[] args) {
		
		student1();
	

	}

}
