package com.corejava;

public class FreeFire {

	static void method1() {
		FreeFire m1=new FreeFire();
		m1.method2();
		method3();
		System.out.println("method 1 called");
	}

	void method2() {
		method4();
		System.out.println("method 2 called");
	}
	static void method3() {
		
		System.out.println("method 3 called");
	}
	void method4() {
		method6();
		
		System.out.println("method 4 called");
	}
	static void method5() {
		method7();
		System.out.println("method 5 called");
	}
	void method6() {
		method5();
		System.out.println("method 6 called");
	}
	static void method7() {
		method9();
		System.out.println("method 7 called");
	}
	void method8() {
		method10();
		System.out.println("method 8 called");
	}
	static void method9() {
		
		System.out.println("method 9 called");
	}
	void method10() {
		System.out.println("method 10 called");
	}
	
	public static void main(String[] args) {
		System.out.println("Main method started");
		
		method1();
		
		
		System.out.println("Main method ended");

	}

}
