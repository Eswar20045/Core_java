package com.corejava;

public class Vehicle {
	
//	Step1: Declaration
//	Static variables
	static int vehicleId=456;
	static String vehicleBrand="BMW";
	
	
	int vehiclePrice;
	 String vehicleModel;
//	while giving static variables without values it is going to access the amin methos to give default values.
//	 While giving instance variables  using declaration directly it is not possible, 
//	 if we want to access the data, we must create the object.
//	 if the system contains static method it is going to check the static , and check the main found, 
//	 if the main method is found it is going to execute first static method and next main method.

	public static void main(String[] args) {
		
//		step2 Initialization
		vehicleId = 123;
		vehicleBrand = "Yamaha";
		
	
		
		System.out.println("******* object 1  info **********");
		Vehicle v=new Vehicle();
//		creating the object
		v.vehiclePrice = 150000;
		v.vehicleModel="Rx100";
		System.out.println("vehicleId :"+ vehicleId);
		System.out.println("vehicleBrand : "+vehicleBrand);
		System.out.println("vehiclePrice : "+v.vehiclePrice);
		System.out.println("vehicleModel : "+v.vehicleModel);
		
		
		System.out.println("******* object 2  info **********");
		Vehicle a=new Vehicle();
//		creating the object
		a.vehiclePrice = 125000;
		a.vehicleModel="R15";
		System.out.println("vehicleId :"+ vehicleId);
		System.out.println("vehicleBrand : "+vehicleBrand);
		System.out.println("vehiclePrice : "+a.vehiclePrice);
		System.out.println("vehicleModel : "+a.vehicleModel);
		
		
		
		
		vehicleId=234;
		vehicleBrand="Hero";
		
		
		System.out.println("******* object 3  info **********");
		Vehicle b=new Vehicle();
//		creating the object
		b.vehiclePrice = 100000;
		b.vehicleModel="Glamour";
		System.out.println("vehicleId :"+ vehicleId);
		System.out.println("vehicleBrand : "+vehicleBrand);
		System.out.println("vehiclePrice : "+b.vehiclePrice);
		System.out.println("vehicleModel : "+b.vehicleModel);
		
		
//		Vehicle is class name
//		Vehicle is class name
//		v is the object reference variable
//		new is the keyword.
//		vehicle() is the constructor calling.
//		new vehicle() is the object .
//		constructor calling means :When you create an object using new, the constructor is called automatically.
//		It is like there is a plan but we need to construct the object ..
		
		
		
//		step3: Accessing the data using static of main method.
	
	
	
	
	}

}
