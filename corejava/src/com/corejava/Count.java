package com.corejava;

public class Count {
	 static int count=0;
	 
	 Count(){
		 count++;
	 }
	void method1() {
		System.out.println("emthod 1 started");
	}
	
	void method2() {
		System.out.println("method 2 started");
	}
	
	public static void main(String[] args) {
		
		Count c1=new Count();
		
		c1.method2();
		System.out.println("Count:"+count);

	}

}
