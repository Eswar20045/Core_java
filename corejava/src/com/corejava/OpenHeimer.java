package com.corejava;

public class OpenHeimer {
	
	
//	Static method 
//	Static methods load only class directly it dont run automatically
//	We need to call the method in main method
	
	static void hello() {
		
		
//		we can able call the access the instance method in static method by creating object
		
		
		System.out.println("hello guys good maorning!!!!");
	}
//	Instance method
//	The method cant load the classes directly we must need to create the object
//	it also need to be called in any method to print
	void welcome() {
		
		hello();
		
		System.out.println("welcome  to my youtube channel:");
	}

	void subscribe() {
		System.out.println("please subscribe my channel");
	}
	
	public static void main(String[] args) {
		
		System.out.println("Main method started");
		
	
		OpenHeimer op = new OpenHeimer();
		op.welcome();
		 op.subscribe();
		
		
		
		System.out.println("Main methos ended");
		

	}

}
// we can able to call static method in static method to call 
//we can able to call instance in instance method to call
// we can able to call static in instance to call y creating the object
//we can able to call instance in static method directly.