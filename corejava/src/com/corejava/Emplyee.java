package com.corejava;

public class Emplyee {
	
	static  String deptName;
	static String location;
	
	int empId;
	String name;
	String mobile;
	String email;
	


	public static void main(String[] args) {
		
		
		deptName="IT";
		location="KPHB";
		
		System.out.println("********* Empoyee 1 Info **************");
		Emplyee emp1 = new Emplyee();
		emp1.empId=1;
		emp1.name="charan";
		emp1.mobile="8317687321";
		emp1.email ="charan86@gmail.com";
		
		
		System.out.println("Dept Name :"+deptName);
		System.out.println("Loaction:"+ location);
		System.out.println("Emplyee ID :" +emp1. empId);
		System.out.println("Emplyee Name :" +emp1. name);
		System.out.println("Emplyee Mobile :" +emp1.mobile);
		System.out.println("Emplyee Email :" +emp1.email);
		
		
		
		
		System.out.println("********* Empoyee 2 Info **************");
		Emplyee emp2 = new Emplyee();
		emp2.empId=2;
		emp2.name="Eswar";
		emp2.mobile="8247658414";
		emp2.email ="ewarreddyenimireddy545@gmail.com";
		
		
		System.out.println("Dept Name :"+deptName);
		System.out.println("Loaction:"+ location);
		System.out.println("Emplyee ID :" +emp2. empId);
		System.out.println("Emplyee Name :" +emp2. name);
		System.out.println("Emplyee Mobile :" +emp2.mobile);
		System.out.println("Emplyee Email :" +emp2.email);
		
		
		System.out.println("********* Empoyee 3 Info **************");
		Emplyee emp3 = new Emplyee();
		emp3.empId=3;
		emp3.name="Yash";
		emp3.mobile="9398043238";
		emp3.email ="yash21@gmail.com";
		
		
		System.out.println("Dept Name :"+deptName);
		System.out.println("Loaction:"+ location);
		System.out.println("Emplyee ID :" +emp3. empId);
		System.out.println("Emplyee Name :" +emp3. name);
		System.out.println("Emplyee Mobile :" +emp3.mobile);
		System.out.println("Emplyee Email :" +emp3.email);
		
		
		
		
	}

}
