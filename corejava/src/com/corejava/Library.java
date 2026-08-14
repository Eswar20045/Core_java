package com.corejava;

public class Library {
	
	static String authorName;
	static String libraryName;
	
	int bookId;
	String bookTitle;
	String librarianName;
	
	void displayBookDetails() {
		
		System.out.println("**************** Book Details 1 ***********************");
		System.out.println("BookID :"+bookId);
		System.out.println("Book Title :"+bookTitle);
		System.out.println("Author Name :"+authorName);
		
		
		
		
		
		
	}
	
	void displayLibraryDetails() {
		
		System.out.println("****************** Library Info ************************");
		System.out.println("Library Name:"+libraryName);
		System.out.println("Librarian Name:"+librarianName);
		
		
	}
	
	void changeLibrarian() {
		
		System.out.println("**************  After Chnage Librarian Name ************************");
////		this.librarianName=librarianName;
//		librarianName=newlibrarianName;
		 librarianName="Eswar";
		System.out.println("Librarian Name: " + librarianName);
		
	}
	
	

	public static void main(String[] args) {
		
		libraryName ="Vasavi Vishva Grundhalayam";
		authorName = " Charan";
		Library a= new Library();
		a.bookId=1;
		a.bookTitle="Love of Signs";
//		System.out.println("**************** Book Details 1 ***********************");
//		System.out.println("BookID :"+a.bookId);
//		System.out.println("Book Title :"+a.bookTitle);
//		System.out.println("Author Name :"+authorName);
//		
		
		Library b= new Library();
		b.bookId=2;
		b.bookTitle="Rich Boy";
//		System.out.println("**************** Book Details  2 ***********************");
//		System.out.println("BookID :"+b.bookId);
//		System.out.println("Book Title :"+b.bookTitle);
//		System.out.println("Author Name :"+authorName);
		
		a.displayBookDetails();
		b.displayBookDetails();
		
		Library c= new Library();
		c.librarianName="Yashwanth";
//		System.out.println(c.librarianName);
		
//		System.out.println("****************** Library Info ************************");
//		System.out.println("Library Name:"+libraryName);
//		System.out.println("Librarian Name:"+c.librarianName);
		
//		c.changeLibrarian("Eswar");
	c.displayLibraryDetails();
	c.changeLibrarian();
//	c.changeLibrarian("Eswar");
//		Library d= new Library();
//		d.librarianName="Manju";
//		
//		c.displayLibraryDetails();
//		d.displayLibraryDetails();
//	
//		Library e= new Library();
//		e.librarianName="Eswar";
//		
		

	}

}
