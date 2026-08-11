package com.corejava;



class A{
	
	B b;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize emthod called from A");
	
	}
}

class B{
	A a;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize emthod called from B");
	}
}

public class TestIslandOfIsolation {

	public static void main(String[] args) {
		
	     
		A obj1= new A();
		B obj2 = new B();
		
		// Objects reference each other
		
		obj1.b=obj2;
		obj2.a=obj1;
		
		 // Remove external references
//		obj1=null;
//		obj2=null;
//		
//		System.out.println("finalized method called from A");
//		System.out.println("finalized method called from B");
//	
		
		
		System.gc();
		

	}
}



