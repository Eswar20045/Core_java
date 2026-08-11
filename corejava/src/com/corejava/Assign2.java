package com.corejava;

public class Assign2 {
	
	static  String companyName="Charan software Solutions";
	
	int productId;
	String productName;
	int productPrice;
	String productInfo;
	
//	void clash() {
////		System.out.println("Company name:"+companyName);
////		System.out.println("Product ID:"+ productId);
////		System.out.println("Product Name:"+productName);
////		System.out.println("Product Info:"+productInfo);
////		System.out.println("product price:"+productPrice);
//	}
//	
	

	public static void main(String[] args) {
		
		Assign2 a= new Assign2();
		a.productId=1;
		a.productName="Bottle";
		a.productInfo="1 litre, blue color";
		a.productPrice=200;
//		a.clash();
		
			System.out.println("Company name:"+companyName);
		System.out.println("Product ID:"+ a.productId);
		System.out.println("Product Name:"+a.productName);
		System.out.println("Product Info:"+a.productInfo);
		System.out.println("product price:"+a.productPrice);
	

	}

}
