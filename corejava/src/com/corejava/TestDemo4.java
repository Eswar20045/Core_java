package com.corejava;

public class TestDemo4 {
	
	@Override
	protected void finalize()  {
		System.out.println("Finalize method called");
	}

	 void method() {
		System.out.println("method called");
		TestDemo4 c = new TestDemo4();
	}
	public static void main(String[] args) {
		
//		
		TestDemo4 a= new TestDemo4();
		System.out.println(a);
//		
		TestDemo4 b = new TestDemo4();
		System.out.println(b);
//		1.Nullify the objects
//		a=null;
//		b=null;
//		
//		2.Re initializing the objects
//		a=b;
//		System.out.println(a);
////		
		
//		3.Anonymous objects
		new TestDemo4(). method();
		
//		4.method inside object
//		creating the object inside the method without calling anything
//		When we create the object in any method which dont contain any references so the gc comes into action to remove it 
		
		
		
		System.gc();
		

	}

}
