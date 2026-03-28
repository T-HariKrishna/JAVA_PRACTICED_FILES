///*
//class Customer{ 
//	private int accountNUmber;
//	private int pinNumber;
//	
//	
//	public void setAccountNUmber(int accountNUmber) {
//		this.accountNUmber = accountNUmber;
//	}
//	public void setPinNumber(int pinNumber) {
//		this.pinNumber = pinNumber;
//	}
//	public int getAccountNUmber() {
//		return accountNUmber;
//	}
//	public int getPinNumber() {
//		return pinNumber;	
//	}
//	
//	
//}
//
//
//public class JavaProgramming {
//	public static void main(String[] args) {
////		Customer cust = new Customer();
////		cust.setAccountNUmber(345609010);
////		cust.setPinNumber(123);
////		System.out.println(cust.getAccountNUmber());
////		System.out.println(cust.getPinNumber());
//		
//	}
//}
//*/
//
///*
//
//import java.util.Scanner;
//class Customer{
//	private int id;
//	private String name ;
//	private String email ;
//	private String address ;
//	Customer(){
//		
//	}
//	public Customer(int id, String name, String email, String address) {
//		super();
//		this.id = id;
//		this.name = name;
//		this.email = email;
//		this.address = address;
//	}
//	public int getId() {
//		return id;
//	}
//	public void setId(int id) {
//		this.id = id;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public String getAddress() {
//		return address;
//	}
//	public void setAddress(String address) {
//		this.address = address;
//	}
//		
//}
// class JavaProgramming{
//	 public static void main (String[] args ) {
//		 
//		  Scanner scan = new Scanner(System.in);
//		  System.out.println("Enter the no of customers");
//		  int n=scan.nextInt();
//		  scan.nextLine();
//		  
//		  Customer[] a = new Customer[n];
//		  
//		  for (int i = 0; i <n; i++) {
//			  
//			  Customer c = new Customer();
//			  System.out.println("Enter the details of "+(i+1));
//			  String input=scan.nextLine();
//			  
//			  String[] arr=input.split(",");
//			  
//			  c.setId(Integer.parseInt(arr[0]));
//			  c.setName(arr[1]);
//			  c.setEmail(arr[2]);
//			  c.setAddress(arr[3]);
//			  
//			  a[i]=c;
//			  
//			  
//		  }
//		  	for (int i = 0; i < a.length; i++)  {
//		  		System.out.println(a[i].getId());
//				  System.out.println(a[i].getName());
//				  System.out.println(a[i].getEmail());
//				  System.out.println(a[i].getAddress());
//			}
//		  
//	 }
//
//		  
// }
//
//
//
// */
//
///*
////1,hari,hari@123,india
// System.out.println("Enter id");
//		  int id=scan.nextInt();
//		  System.out.println("Enter name");
//		  String name=scan.next();
//		  System.out.println("Enter email");
//		  String email=scan.next();
//		  System.out.println("Enter address");
//		  String address=scan.next();
//		  
//		  
//String input=scan.nextLine();
//		  String[] arr=input.split(",");
//		  c.setId(Integer.parseInt(arr[0]));
//		  c.setName(arr[1]);
//		  c.setEmail(arr[2]);
//		  c.setAddress(arr[3]);
// */
//
///*
////toString method
//public class JavaProgramming extends Object { // jvm automatically inherits the class if it is inherited by the programmer 
//	int a=9;
//	
//	public String toString() {
//        return a+" ";//output is 9
//    }
//	
//	public static void main(String[] args) {
//		int b=33;
//		JavaProgramming pro = new JavaProgramming();
//		System.out.println(b);
//		System.out.println(pro.toString());//System.out.println(pro.toString(); ->  programming@24d46ca6  address or hashcode of an object
//	}
//}
//
//*/
//
///*
//
////toString() method
//public class JavaProgramming extends Object { // jvm automatically inherits the class if it is inherited by the programmer 
//	int a=9;
//	
//	
//	
//	@Override
//	public String toString() {
//		return "JavaProgramming [a=" + a + "]";
//	}
//
//
//
//	public static void main(String[] args) {
//		int[] a= {1,2,3};
//		System.out.println(a.toString());
//	}
//}
//
//*/
//
///*
//
////Association=fAggregation + Composition
//
//
//class Heart{
//	private int weight;
//	private int bpm;
//	public Heart(int weight, int bpm) {
//		this.weight = weight;
//		this.bpm = bpm;
//	}
//	public int getWeight() {
//		return weight;
//	}
//	public void setWeight(int weight) {
//		this.weight = weight;
//	}
//	public int getBpm() {
//		return bpm;
//	}
//	public void setBpm(int bpm) {
//		this.bpm = bpm;
//	}
//	
//}
//
//class Brain{
//	private int weight;
//	private String colour;
//	public Brain(int weight, String colour) {
//		this.weight = weight;
//		this.colour = colour;
//	}
//	public int getWeight() {
//		return weight;
//	}
//	public void setWeight(int weight) {
//		this.weight = weight;
//	}
//	public String getColour() {
//		return colour;
//	}
//	public void setColour(String colour) {
//		this.colour = colour;
//	}
//	
//}
//
//class Bike{
//	private String brand;
//	private int mileage;
//	public Bike(String brand, int mileage) {
//		this.brand = brand;
//		this.mileage = mileage;
//	}
//	public String getBrand() {
//		return brand;
//	}
//	public void setBrand(String brand) {
//		this.brand = brand;
//	}
//	public int getMileage() {
//		return mileage;
//	}
//	public void setMileage(int mileage) {
//		this.mileage = mileage;
//	}
//	
//}
//
//class Book{
//	private String name;
//	private String author;
//	public Book(String name, String author) {
//		this.name = name;
//		this.author = author;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public String getAuthor() {
//		return author;
//	}
//	public void setAuthor(String author) {
//		this.author = author;
//	}
//}
//
//class Student{
//	Heart heart=new Heart(10,120);//Heart is tightly bonded to the student class
//	Brain brain=new Brain(10,"yellow");//Brain is tightly bonded to the student class
//	
//	public void hasA(Bike bike) {//Bike is loosely bonded to the student class
//		System.out.println(bike.getBrand());
//		System.out.println(bike.getMileage());
//	}
//	
//	//to access this Book class type object is required i.e pass the hashCode or reference 
//	public void hasA(Book book) {//Book is loosely bonded to the student class
//		System.out.println(book.getName());
//		System.out.println(book.getAuthor());
//	}
//}
//
//class JavaProgramming{
//	 public static void main (String[] args ) {
//		 
//		 Student student = new Student();
//		 
//		 Bike bike = new Bike("Hero",60);
//		 Book book = new Book("Secret","jhon");
//		 
//		 student.hasA(bike);//calls the student method which has bike  
//		 student.hasA(book);
//		 
//		 System.out.println(student.heart.getWeight());
//		 System.out.println(student.heart.getBpm());
//		 
//		 System.out.println(student.brain.getWeight());
//		 System.out.println(student.brain.getColour());
//		 
////		 student=null;//if student is die heart and brain will be gone but bike & book will be there
////		System.out.println(bike.getBrand());
////		System.out.println(bike.getMileage());
////		System.out.println(book.getName());
////		System.out.println(book.getAuthor());
//		 
//	 }
// }
//		 
//		 
//*/
//
///*
//interface Check{
//	void add();
//	void sub();
//	default void mul() {
//		
//	}
//	 static void display() {
//		 
//	 }
//	
//}
// class JavaProgramming{
//	 
//	 public static void main (String[] args ) {
//		 
//	 }
// }
//*/
///*
//interface Parent{
//	void add();
//}
//class child implements Parent{
//	public void add() {
//		System.out.println("3");
//	};
//	public void sub() {
//		System.out.println("0"); 
//	}
//	
//}
//class JavaProgramming{
//	 
//	 public static void main (String[] args ) {
//		 child child = new child(); 
//		 child.add();
//		 child.sub();
//	 }
//}
//*/
//
///*
////to avoid Reduntant 
//interface Parent{
//	static void father() {
//		int a=reduntantCode();
//	}
//	 
//	static void mother() {
//		int a=reduntantCode();
//		System.out.println(a);
//	}
//    
//   static private  int reduntantCode(){
//    	return 12;
//    }
//}
//
//class Child implements Parent  {
//	
//}
//
//class JavaProgramming{
//	 
//	 public static void main (String[] args ) {
//		 //Parent.reduntantCode();
//		 Child child = new Child();
//		 Parent.mother();
//	 }
//}
//*/
//
///*
////method hiding
//class Parent{
//	
//	 void sub() {
//		System.out.println("Sub");
//	}
//	
//}
//
//class Child extends Parent {
//	
//	
//	@Override
//	void sub() {
//		// TODO Auto-generated method stub
//		super.sub();
//	}
//	
//}
//
//class JavaProgramming{
//	 
//	 public static void main (String[] args ) {
////	  Parent p=new Child();//
////	  p.sub();//p is the reference
//		 //same as
//	  Parent.sub();//parent (class name ) is the reference
//	 }
//}
//
//*/
//
///*
//
//@FunctionalInterface
////built in FunctionalInterface is Runnable
////public interface Runnable {
////    
////      Runs this operation.
////    
////    void run();
////}
//
//
//
//interface Demo{
//  void disp();	 
//   
//}
//
//class JavaProgramming{
//	 
//	 public static void main (String[] args ) {
//	
//	 }
//}
//*/
//
///*
////JAVA give as public abstract
//interface demo{
//	void disp();// but JAVA give as public abstract void disp();
//}
//
//class demo2 implements demo{
//	
////	@Override
////	void disp() {//error b/c Cannot reduce the visibility of the inherited method from demo
////		System.out.println("hello");
////	}
//	
//	@Override
//	public void disp() {
//		System.out.println("hello");
//	}
//}
//
//class JavaProgramming{
//	 
//	 public static void main (String[] args ) {
//	
//	 }
//}
//*/
//
///*
////Normal class
//@FunctionalInterface
//interface Demo {
//	void disp();// but JAVA give as public abstract void disp();
//}
//
//class Demo2 implements Demo {
//	@Override
//	public void disp() {
//		System.out.println("hello");
//	}
//}
//
//class JavaProgramming {
//
//	public static void main(String[] args) {
//		Demo2 d = new Demo2();
//		d.disp();
//	}
//}
//
//*/
//
///*
////Using inner class
//@FunctionalInterface
//interface Demo {
//	void disp();// but JAVA give as public abstract void disp();
//}
//
//class JavaProgramming {
//
//	public static void main(String[] args) {
//		class Demo2 implements Demo {
//			@Override
//			public void disp() {
//				System.out.println("hello");
//			}
//		}
////		Demo2 d = new Demo2();//tight coupling i.e., child object child reference
////		d.disp();
//		
//		Demo d = new Demo2();//loose coupling i.e., achieved polymorphism child object pointing to parent reference
//		d.disp();
//	}
//}
//*/
//
///*
////Using Anonymous class and also we can achieve polymorphism
//@FunctionalInterface
//interface Demo {
//	void disp();// but JAVA give as public abstract void disp();
//}
//
//class JavaProgramming {
//
//	public static void main(String[] args) {
//		Demo d=new Demo(){
//			@Override
//			public void disp() {
//				System.out.println("hello");
//			}
//		};
//		
//		d.disp();
//	}
//}
//
//*/
//
///*
//
////Lambda Expression
//@FunctionalInterface
//interface Demo {
//	void disp(int a);// but JAVA give as public abstract void disp();
//}
//
//class JavaProgramming {
//
//	public static void main(String[] args) {
//	 Demo d=(a)->{System.out.println("Hello");};//works only for @FunctionalInterface
//
//	 //or
////	 Demo d=a->{System.out.println("Hello");};//works only for @FunctionalInterface
//	
//	 
//	 d.disp(6);
//	}
//}
//
//*/
//
//
///*
////Exception Hierarchy
//import java.util.Scanner;
//
//class JavaProgramming {
//	public static void main(String[] args) {
//		Scanner scan = new Scanner(System.in);
//		try {
////			System.out.println(scan.nextInt()/scan.nextInt());
//			int[] ar=new int[-1];
//		}
//		catch(NegativeArraySizeException e ){
//			System.out.println(e);
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//			
//		}
//		
//		
//	}
//}
//
//*/
//
//
//
//
///*
//
////ATM Program 
//import java.util.InputMismatchException;
//import java.util.Scanner;
//
//class InvalidPinException extends Exception{
//	@Override
//	public String getMessage() {
//		return "Inavlid pin number";
//	}
//}
//
//class Atm{
//	
//	private int pinNum=1234;
//	int depositAmount;
//	int pin;
//	int balance=5000;
//	int amount;
//	
//	Scanner scan = new Scanner(System.in);
//	public int getPinNum() {
//		return pinNum;
//	}
//
//	public void setPinNum(int pinNum) {
//		this.pinNum = pinNum;
//	}
//	
//	public void setPinNum(Object pinNum) {
//		this.pinNum = (int) pinNum;
//	}
//
//	public void acceptInput() {
//		System.out.println("Plese enter your pin number");
//		
//		this.pin=scan.nextInt();
//	}
//	
//	public  void verifyPin() throws Exception{
//		if(this.pinNum==this.pin) {
//			System.out.println("Entered pin is valid");
//			
//		}
//		else {
//			System.out.println(new InvalidPinException().getMessage());
//			throw new InvalidPinException();
//		}
//	}
//	
//	public void showBalance() {
//		cardBlock();
//		System.out.println("Your current balance is: "+balance);
//		
//	}
//	
//	public void withDrawMoney() throws Exception{ 
//		
//		cardBlock();
////    	try {
////    		acceptInput();
////    		verifyPin();
////    	}
////    	catch(Exception e) {
////    		try {
////        		acceptInput();
////        		verifyPin();
////        	}
////        	catch(Exception g) {
////        		try {
////            		acceptInput();
////            		verifyPin();
////            	}
////            	catch(Exception f ) {
////            		System.out.println("Your atm card is bolcked!!! Please contact your nearest  Bank");
////            		return;
////            	}
////        		
////        	}
////    	}
//    	System.out.println("Enter amount to withdraw");
//		this.amount =scan.nextInt();
//		if(this.amount<=this.balance) {
//			System.out.println("Your transaction is being processing");
//			Thread.sleep(1000);
//			System.out.println("Transaction successful");
//			Thread.sleep(1000);
//			System.out.println("Collect your "+ amount +" rupees");
//			balance-=amount;
//			Thread.sleep(1000);
//			System.out.println("Your remainin balance is "+balance);
//		}
//		else {
//			System.out.println("Insufficient balance");
//		}	
//	}
//	
//	public void depositMoney() { 
//		cardBlock();
//		System.out.println("Enter deposit amount");
//		int depositAmount=scan.nextInt();
//		if(depositAmount>0) {
//			this.balance+=depositAmount;
//			System.out.println("Your deposit "+depositAmount +" is successful");
//		}
//		else {
//			System.out.println("Please enter a valid amount");
//		}
//		showBalance();
//	}
//	
//	
//	
//	
//	private void cardBlock() {
//		int attempts=3;
//		while(attempts>0) {
//			try {
//				acceptInput();
//				verifyPin();
//				break;
//			}
//			catch(InputMismatchException a) {
//				
//				attempts--;
//				System.out.println("Invalid input. Please enter a numeric PIN. Attempts remaining: " + attempts);
//				if(attempts==0) {
//					System.out.println("Your atm card is bolcked!!! Please contact your nearest  Bank");
//					System.exit(0);
//				}
//			}
////			catch() {
////				
////			}
//			catch(Exception e) {
//				attempts--;
//				if(attempts==0) {
//					System.out.println("Your atm card is bolcked!!! Please contact your nearest  Bank");
//					System.exit(0);
//				}
//			}
//		}
//		
//	}
//	
//	
//	public void pinNumberChange() {
//		System.out.println("Enter your new pin number");
//		int newPin1=scan.nextInt();
//		System.out.println("Enter your pin number again to confirm");
//		int newPin2=scan.nextInt();
//		if(newPin1==newPin2) {
//			pinNum=newPin1;
//			System.out.println("Your pin number changed successfully");
//		}
//		else {
//			System.out.println("enter your given pin number correctly");
//		}
//	}
//	
//}
//
//class Bank{
//	
//	private int OTP=9876;
//	Scanner scan = new Scanner(System.in);
//	void method() {
//		System.out.println("Welcome to our Bank");
//		new Atm().pinNumberChange();
//	}
//	
//	public void unblockCard() {
//		System.out.println("Enter your phone number");
//		System.out.println(scan.nextInt());
//		System.out.println("Enter OTP");
//		
//		int otp=scan.nextInt();
//		if(OTP==otp) {
//			System.out.println("Your card is unblocked");
//		}
//		else {
//			System.out.println("your otp is invalid \nResend OTP");
//		}
//	}
//}
//
//class JavaProgramming {
//	public static void main(String[] args) throws Exception {
//		Scanner scan = new Scanner(System.in);
//	    Atm atm = new Atm();
//	    Bank bank=new Bank();
//	    while (true) {
//	        System.out.println("\nATM Menu:");
//	        System.out.println("1. Show Balance");
//	        System.out.println("2. Deposit Money");
//	        System.out.println("3. Withdraw Money");
//	        System.out.println("4. Change PIN");
//	        System.out.println("5. Contact Bank");
//	        System.out.println("6. Exit");
//	        
//	        int choice = scan.nextInt();
//	        switch (choice) {
//	            case 1:
//	                atm.showBalance();
//	                break;
//	            case 2:
//	                atm.depositMoney();
//	                break;
//	            case 3:
//	                atm.withDrawMoney();
//	                break;
//	            case 4:
//	                atm.pinNumberChange();
//	                break;
//	            case 5:
//	            	System.out.println("Entered into BANK");
//	            	System.out.println("1.pin number change");
//	            	System.out.println("2.To unblock card");
//	            	System.out.println("3.Exit Bank");
//	            	int options=scan.nextInt();
//	            	switch(options) {
//	            		case 1:
//	            			bank.method();
//	            			break;
//	            		case 2:
//	            			bank.unblockCard();
//	            			break;
//	            		case 3:
//	            			System.out.println("Thank you for using our services");
//	            			break;
//	            		default:
//	            			System.out.println("Invalid choice. Please try again.");
//	            	}
//	            	return;
//	            case 6:
//	                System.out.println("Thank you for using the ATM! visit again.");
//	                return;
//	            default:
//	                System.out.println("Invalid choice. Please try again.");
//	        }
//	    }
//	
////	    atm.pinNumberChange();
//	    
////	    if(atm.getPinNum()!=0) {
////	    	System.out.println(atm.getPinNum());
////	    }
////	    else {
////	    	System.out.println("You didn't set a pin number");
////	    }
//	    
//
//	    
////	    try {
////	    	atm.acceptInput();
////	    	atm.verify();
////	    }
////	    catch(Exception e) {
////	    	try {
////	    		atm.acceptInput();
////		    	atm.verify();
////		    }
////		    catch(Exception f) {
////		    	try {
////		    		atm.acceptInput();
////			    	atm.verify();
////			    }
////			    catch(Exception g) {
////			    	System.out.println("Your atm card is bolcked!!! Please contact your nearest  Bank");
////			    }
////		    }
////	    }
//	    
////	    atm.showBalance(); 
////	    atm.depositMoney();
////	    atm.showBalance();
//	    
////	    atm.withDrawMoney();
//	    
//	    
//	    
////	    Bank bank = new Bank();
////	    atm.setPinNum(bank.pinNumberChange());
////	    System.out.println(atm.getPinNum());
////	    
////	    atm.withDrawMoney();
////	    atm.showBalance(); 
//	}
//}
//
//
//*/
//
//
//
///*
////Multi-threading  by extending Thread class
//class Task1 extends Thread{
//	
//	
//	@Override
//	public void run() {
//		
//		System.out.println("0.Printing alphabets from "+Thread.currentThread());
//		
//		try {
//			for(int i=65;i<=70;i++) {
//				System.out.println((char)i);
//				Thread.sleep(2000);
//			}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//		
//	}
//}
//
//class Task2 extends Thread {
//	@Override
//	public void run() {
//		
//		System.out.println("1.Printing integers from "+Thread.currentThread());
//		try {
//			for(int i=1;i<=5;i++) {
//			System.out.println(i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//		
//	}
//}
//
//class Task3 extends Thread{
//	 
//	@Override
//	public void run() {
//		
//		System.out.println("2.Printing real numbers from "+Thread.currentThread());
//		try {
//			for(int i=1;i<=5;i++) {
//				System.out.println((float)i);
//				Thread.sleep(2000);
//			}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//		
//	}
//}
//
//class JavaProgramming{
//	public static void main(String[] args) throws Exception {
//	Task1 t1 = new Task1();	
//	Task2 t2 = new Task2();	
//	Task3 t3 = new Task3();	
//	t1.start();
////	t1.join();//excute line by line
//	t2.start();
//	
//	t3.start();
//	Thread t=Thread.currentThread();
//	System.out.println(t);
//	}
//}
//
//
//*/
//
///*
////Multi-Threading by Runnable Interface
//
//class Task1 implements Runnable{
//	
//	@Override
//	public void run(){
//		System.out.println("0.Printing integers from "+Thread.currentThread());
//		try {
//			for(int i=1;i<=5;i++) {
//			System.out.println(i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//class Task2 implements Runnable{
//	@Override
//	public void run(){
//		System.out.println("1.Printing float from "+Thread.currentThread());
//		try {
//			for(int i=1;i<=5;i++) {
//			System.out.println((float)i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//
//class Task3 implements Runnable{
//	@Override
//	public void run(){
//		System.out.println("2.Printing Alphabets from "+Thread.currentThread());
//		try {
//			for(int i=65;i<70;i++) {
//			System.out.println((char)i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//
//class JavaProgramming{
//	public static void main(String[] args) {
//		Task1 mt1 = new Task1();
//		Task2 mt2 = new Task2();
//		Task3 mt3 = new Task3();
//		
//		Thread t1=new Thread(mt1);
//		Thread t2=new Thread(mt2);
//		Thread t3=new Thread(mt3);
//		
//		t1.start();
//		t2.start();
//		t3.start();
//	}
//}
//
//*/
//
///*
//
////using single run() method 
//
////class MultiTasker implements Runnable{
//class MultiTasker extends Thread{
//	@Override
//	public void run() {
//		if(Thread.currentThread().getName().equals("Integer")) {
//			printIntegers();
//		}
//		else if(Thread.currentThread().getName().equals("Float")) {
//			printFloat();
//		}
//		else if(Thread.currentThread().getName().equals("Alphabet")) {
//			printAlphabets();
//		}
//	}
//	
//	public void printIntegers(){
//		System.out.println("0.Printing integers from "+Thread.currentThread());
//		try {
//			for(int i=1;i<=5;i++) {
//			System.out.println(i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//	
//	public void printFloat(){
//		System.out.println("1.Printing float from "+Thread.currentThread());
//		try {
//			for(int i=1;i<=5;i++) {
//			System.out.println((float)i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//	
//	
//	public void printAlphabets(){
//		System.out.println("2.Printing Alphabets from "+Thread.currentThread());
//		try {
//			for(int i=65;i<=70;i++) {
//			System.out.println((char)i);
//			Thread.sleep(2000);
//		}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//
//class JavaProgramming{
//	public static void main(String[] args) {
//		MultiTasker mt1 = new MultiTasker();
//		MultiTasker mt2 = new MultiTasker();
//		MultiTasker mt3 = new MultiTasker();
//		
//
//// while implementing  Runnable interface to use single run() method
////		Thread t1=new Thread(mt1);
////		Thread t2=new Thread(mt2);
////		Thread t3=new Thread(mt3);
////		
////		t1.setName("Integer");
////		t2.setName("Float");
////		t3.setName("Alphabet");
////		
////		t1.start();
////		t2.start();
////		t3.start();
//
//// while extending  Thread class to use single run() method
//		mt1.setName("Integer");
//		mt2.setName("Float");
//		mt3.setName("Alphabet");
//		
//		mt1.start();
//		mt2.start();
//		mt3.start();
//		
//		
//	}
//}
//
//
//*/
//
///*
//
//
////To implement code for Daemon thread
//
//class MainGuy extends Thread{//user thread
//	@Override
//	public void run() {
//		
//		HelperGuy1 helperGuy1 = new HelperGuy1();
//		HelperGuy2 helperGuy2 = new HelperGuy2();
//		
//		helperGuy1.setDaemon(true);
//		helperGuy2.setDaemon(true);
//		
//		helperGuy1.start();
//		helperGuy2.start();
//		
//		try {
//			System.out.println("Main character born");
//			Thread.sleep(3000);
//			System.out.println("Main guy turned to age 10");
//			Thread.sleep(3000);
//			System.out.println("Main guy went to school");
//			Thread.sleep(3000);
//			System.out.println("Main guy eat food along with them");
//			Thread.sleep(3000);
//			System.out.println("Main guy turned to 16 ");
//			Thread.sleep(3000);
//			System.out.println("Main guy joined engineering ");
//			Thread.sleep(3000);
//			System.out.println("Main guy is chilling");
//			Thread.sleep(3000);
//			System.out.println("Main guy graduated");
//			Thread.sleep(3000);
//			System.out.println("Main guy  died in an accident");
//			Thread.sleep(3000);
//			System.out.println("Main characterization ended here");
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//
//class HelperGuy1 extends Thread{ //daemon thread
//	@Override
//	public void run() {
//		try {
//			for( ; ; ) {
//				System.out.println("Helper guy 1 with main character");
//				Thread.sleep(2000);
//			}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//
//class HelperGuy2 extends Thread{//daemon thread
//	@Override
//	public void run() {
//		try {
//			for( ; ; ) {
//				System.out.println("Helper guy 2 with main character");
//				Thread.sleep(2000);
//			}
//		}
//		catch(InterruptedException e) {
//			System.out.println("Helper Guy 2 interrupted.");
//			
//		}
//	}
//}
//
//class JavaProgramming{
//	public static void main(String[] args) {
//		MainGuy mainGuy = new MainGuy();
//		
//		mainGuy.start();
//		
//	}
//}
//
//
//*/
//
//
///*
//
////Thread life cycle
//
//class Warriors extends Thread {
//	String resourse1 = "Bramhastra";
//	String resourse2 = "Pashupathistra";
//	String resourse3 = "Nagastra";
//
//	@Override
//	public void run() {
//		if (Thread.currentThread().getName().equals("Arjuna")) {
//			arjuna();
//		} else {
//			karna();
//		}
//	}
//
//	public void arjuna() {
//		System.out.println("right now " + Thread.currentThread().getName());
//		try {
//			Thread.sleep(5000);
//			synchronized (resourse1) {
//				System.out.println("Arjuna acquires "+resourse1);
//				Thread.sleep(5000);
//				synchronized (resourse2) {
//					System.out.println("Arjuna acquires "+resourse2);
//					Thread.sleep(5000);
//					synchronized (resourse3) {
//						System.out.println("Arjuna acquires "+resourse3);
//					}
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	public void karna() {
//		System.out.println("right now " + Thread.currentThread().getName());
//		try {
//			Thread.sleep(5000);
//			synchronized (resourse1) {
//				System.out.println("Karna acquires "+resourse1);
//				Thread.sleep(5000);
//				synchronized (resourse2) {
//					System.out.println("Karna acquires "+resourse2);
//					Thread.sleep(5000);
//					synchronized (resourse3) {
//						System.out.println("Karna acquires "+resourse3);
//					}
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//}
//
//class JavaProgramming {
//	public static void main(String[] args) {
//		Warriors w1 = new Warriors();
//		w1.setName("Arjuna");
//
//		Warriors w2 = new Warriors();
//		w2.setName("Karna");
//		
//		w1.start();
//		w2.start();
//
//	}
//}
//
//*/
//
//
//
///*
//
////producer consumer problem (notify() & (wait()-->needs try-catch blocks) )
//
//class Queue{
//	private int data;
//	boolean isDataPresent;
//	
//	public synchronized void setData(int data) {
//		
//		try {
//			if(isDataPresent==false) {
//				this.data=data;
//				System.out.println("Produer produced the data "+data);
//				isDataPresent=true;
//				notify();
//			}
//			else {
//				wait();
//			}
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//	
//	public synchronized void getData() {
//		if(isDataPresent==true) {
//			System.out.println("Consumer consumed the data "+data);//2796	//235027
//			isDataPresent=false;
//			notify();
//		}
//		else {
//			try {
//				wait();
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//		}
//		}
//}
//
//class Producer extends Thread{
//	
//	Queue a;
//	Producer(Queue q){//passing the reference to access the set and get data
//		this.a=q;
//	}
//	
//	@Override
//	public synchronized  void run() {
//		int i=1;
//		for( ; ; ) {
//			a.setData(i++);
//		}
//	}
//}
//
//
//class Consumer extends Thread{
//	
//	Queue b;
//	Consumer(Queue q){
//		this.b=q;
//	}
//	
//	@Override
//	public synchronized void run() {
//		for( ; ; ) {
//			b.getData();
//		}
//	}
//}
//
//
//
//
//class JavaProgramming {
//	public static void main(String[] args) {
//		Queue q = new Queue();
//		Producer p = new Producer(q);
//		Consumer c = new Consumer(q);
//		p.start();
//		c.start();
//	}
//}
//
//
//*/
//
//
////-------------------------Collections---------------
////ArraYList
//
//
//
//
//
//
///*
//
////fail-fast & fail-safe
//
//
//import java.util.*;
//
//
//public class JavaProgramming {
//    public static void main(String[] args) {
//        Set<String> li = new TreeSet<String>();  // Step 1: Create a list
//        li.add("A");
//        li.add("B");
//        li.add("C");
//        System.out.println(li);  // Step 2: Print the original list
//
//        Iterator<String> itr = li.iterator();  // Step 3: Create an iterator
//        
//        while (itr.hasNext()) {  // Step 4: Iterate through the list
//            String a = itr.next();  // Step 5: Get the next element
//            System.out.println(a);  // Step 6: Print the current element
//            if (a.equals("B")) {  // Step 7: Check if the current element is "B"
//                li.remove("B");  // Step 8: Direct modification (incorrect way during iteration)
//            }
//        }
////        try {
////    	  
////
////	} catch (Exception e) {
////		System.out.println(e);
////	}
//        System.out.println(li);
//    }
//}
//
//
//
//*/
//
//
//
///*
//
//
//
//import java.util.ArrayList;
//
//
//
//class JavaProgramming   {
//	public static void main(String[] args) {
//		ArrayList al1 = new ArrayList();
//		al1.add(1);
//		al1.add(2);
//		al1.add(3);
//		al1.add(4);
//		al1.add(5);
////		System.out.println(al1);
//		ArrayList<Integer> al2 = new ArrayList<>();
//		al1.add(5,5.5);
//		al2.add(6);
//		al2.add(7);
//		al2.add(8);
//		al2.add(9);
//		al2.add(10);
//		System.out.println(al2);
//		System.out.println(al2.getClass());//class java.util.ArrayList
//		
//		
////		al2.retainAll();
//		
//		
////		System.out.println(al2);
////		al1.addAll(0,al2);
////		System.out.println(al1);
//		
//		
//	}
//}
//
//
//*/
//
//
//
////Comparable interface have compareTo(-) method
//
//
////import java.util.ArrayList;
////import java.util.Collections;
////import java.util.Scanner;
////class Employee implements Comparable<Employee>{
////	private int id;
////	private String name;
////	private String gmail;
////	private int salary;
////	
////	Employee(int id,String name,String gmail,int salary){
////		this.id=id;
////		this.name=name;
////		this.gmail=gmail;
////		this.salary=salary;
////	}
////	public Employee() {
////
////	}
////	public int getId() {
////		return id;
////	}
////	public void setId(int id) {
////		this.id = id;
////	}
////	public String getName() {
////		return name;
////	}
////	public void setName(String name) {
////		this.name = name;
////	}
////	public String getGmail() {
////		return gmail;
////	}
////	public void setGmail(String gmail) {
////		this.gmail = gmail;
////	}
////	public int getSalary() {
////		return salary;
////	}
////	public void setSalary(int salary) {
////		this.salary = salary;
////	}
////	
////	@Override
////	public String toString() {
////		return id+" "+name;
////	}
////	
////	/**
////	 * You cann't provide lambda expression for Comparable interface although it is an functional interface
////	 * compare to requires this keyword to represent currently executing object to compare with another
////	 * you can't use the this keyword to refer to the current instance of the object,
////	 * because lambda expressions don't have their own this reference. 
////	 * The this reference in the lambda would not behave as expected and would cause a compile-time error.
////	 *  <---------------IMPORTANT--------------------------->
////	 * Lambda Expressions for Functional Interfaces: Although Comparable is a functional interface (it has only one method),
////	 * lambda expressions in Java are typically used for methods that take parameters but don't involve the this keyword directly 
////	 * in the comparison logic. Since compareTo relies on the this instance (the current object) to compare it with another instance, 
////	 * it must be implemented as a regular method in the class
////	 */
////	
////	
//////  Comparable<Employee> compareTo=(Employee e2)-> { Won't work
//////		
//////		Integer id1=this.id;
//////		Integer id2=e2.id;
//////		
//////		return id1.compareTo(id2);
//////	};
////	
////	@Override
////	public  int compareTo(Employee e2) { 
////		
////		Integer id1=this.id;
////		Integer id2=e2.id;
////		
////		return id1.compareTo(id2);
////	}
//////	@Override
//////	public  int compareTo(Employee e2) {
//////		Employee e1=this;
//////		Integer id1=e1.id;
//////		Integer id2=e2.id;
//////		
//////		
//////		return id1.compareTo(id2);
////////		if(id1>id2) {
////////			return 1;//need swap
////////		}
////////		else if(id2>id1) {
////////			return -1;//no need swap
////////		}
////////		else {
////////			return 0;//no need swap
////////		}
//////	}
////	
////}
////class JavaProgramming{
////	public static void main(String[] args) {
//////		Employee e1 = new Employee(1,"hari","hari@gamil.com",25000);
//////		Employee e2 = new Employee(3,"raju","raju@gamil.com",29000);
//////		Employee e3 = new Employee(4,"ramu","ramu@gamil.com",27500);
//////		Employee e4 = new Employee(2,"ramu","ramu@gamil.com",27500);
//////		Employee e5 = new Employee(0,"ramu","ramu@gamil.com",27500);
////
////		Scanner scan = new Scanner(System.in);
////		
//////		ArrayList<Employee> al = new ArrayList<Employee>();
////		ArrayList<Employee> al = new ArrayList<Employee>();//to store objects
////		
////		System.out.println("Enter no of employee details");
////		int n=scan.nextInt();
////		scan.nextLine();
////		for (int i = 0; i < n;i++) {
////			Employee e = new Employee();
////			
////			System.out.println("Enter details of employee"+(i+1));
////			String input=scan.nextLine();
////			
////			String[] a=input.split(",");
////			
////			//set data
////			e.setId(Integer.parseInt(a[0]));
////			e.setName(a[1]);
////			e.setGmail(a[2]);
////			e.setSalary(Integer.parseInt(a[3]));
////			al.add(e);		
////		}
////		 
////		
//////		ArrayList<Integer> al = new ArrayList<Integer>();
////		
//////		al.add(e1);
//////		al.add(e2);
//////		al.add(e3);
//////		al.add(e4);
//////		al.add(e5);
////		
//////		al.add(3);
//////		al.add(1);
//////		al.add(2);
////
////		Employee e = new Employee();
////		System.out.println(al);
////		Collections.sort(al);
////		System.out.println(al);
////		
////	}
////}
//
//
//
//
//
//
//
//
//
//

/*
 * 
 * 
 * ////Comparator & comparable interfaces having compare(-,-) & compareTo(-)
 * methods
 * 
 * 
 * 
 * import java.util.*;
 * 
 * class AgeComparatorL2H implements Comparator<Employee>{
 * 
 * 
 * @Override public int compare(Employee e1, Employee e2) { Integer
 * id1=e1.getId(); Integer id2=e2.getId(); return id1.compareTo(id2); } }
 * 
 * class AgeComparatorH2L implements Comparator<Employee>{
 * 
 * 
 * @Override public int compare(Employee e1, Employee e2) { Integer
 * id1=e1.getId(); Integer id2=e2.getId(); return -(id1.compareTo(id2));
 * 
 * } }
 * 
 * class NameComparator implements Comparator<Employee>{
 * 
 * 
 * @Override public int compare(Employee e1, Employee e2) { return
 * e1.getName().compareTo(e2.getName()); } }
 * 
 * class GmailComparator implements Comparator<Employee>{
 * 
 * 
 * @Override public int compare(Employee e1, Employee e2) { return
 * e1.getGmail().compareTo(e2.getGmail()); } }
 * 
 * 
 * class Employee {//or implements Comparable<Employee> interface private int
 * id; private String name; private String gmail; private int salary;
 * 
 * Employee(){
 * 
 * }
 * 
 * Employee(int id,String name,String gmail,int salary){ this.id=id;
 * this.name=name; this.gmail=gmail; this.salary=salary; }
 * 
 * public int getId() { return id; }
 * 
 * public void setId(int id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getGmail() { return gmail; }
 * 
 * public void setGmail(String gmail) { this.gmail = gmail; }
 * 
 * public int getSalary() { return salary; }
 * 
 * public void setSalary(int salary) { this.salary = salary; }
 * 
 * @Override public String toString() { return id+"-"+name+"-"+gmail+"-"+salary;
 * }
 * 
 * // @Override // public int compareTo(Employee e2) { // Integer id1=this.id;
 * // Integer id2=e2.id; // // return id1.compareTo(id2); // }
 * 
 * }
 * 
 * 
 * 
 * class JavaProgramming { public static void main(String[] args) { Scanner
 * scan=new Scanner(System.in);
 * 
 * AgeComparatorL2H d1 = new AgeComparatorL2H(); AgeComparatorH2L d2 = new
 * AgeComparatorH2L(); NameComparator d3 = new NameComparator(); GmailComparator
 * d4 = new GmailComparator();
 * 
 * System.out.
 * println("Enter the option you want\n 1.low to high\n 2.high to low\n 3.sort a/c to name\n 4.sort a/c to gmail"
 * ); int option =scan.nextInt(); TreeSet<Employee> ts=null; if(option ==1) {
 * ts=new TreeSet<Employee>(d1);// TreeSet(Comparator<? super E> comparator)
 * {this(new TreeMap<>(comparator));} constructor } else if(option==2) { ts=new
 * TreeSet<Employee>(d2); } else if(option==3) { ts=new TreeSet<Employee>(d3); }
 * else if(option==4) { ts=new TreeSet<Employee>(d4); } else {
 * System.out.println("Invalid option"); System.exit(0); }
 * 
 * System.out.println("Enter the no of details of employees"); int
 * n=scan.nextInt(); scan.nextLine();
 * 
 * 
 * for (int i = 0; i < n; i++) {
 * 
 * System.out.println("Enter the no of details of employee "+(i+1)); Employee e
 * = new Employee(); String input=scan.nextLine(); String a[]=input.split(",");
 * 
 * e.setId(Integer.parseInt(a[0])); e.setName(a[1]); e.setGmail(a[2]);
 * e.setSalary(Integer.parseInt(a[3]));
 * 
 * ts.add(e); }
 * 
 * 
 * System.out.println(ts); scan.close(); } }
 * 
 * 
 * 
 * 
 */

/*
 * import java.util.ArrayList; import java.util.Collections; import
 * java.util.Comparator; //implements Comparable<Student> class Student { int
 * id; String name;
 * 
 * public Student() {
 * 
 * }
 * 
 * public Student(int id, String name) { super(); this.id = id; this.name =
 * name; }
 * 
 * public int getId() { return id; }
 * 
 * public void setId(int id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * @Override public String toString() {
 * 
 * return id + " " + name; } // // @Override // public int compareTo(Student s2)
 * { // return Integer.compare(this.id,s2.id); // }
 * 
 * }
 * 
 * class JavaProgramming { public static void main(String[] args) { //
 * System.out.println("Enter student id and name");
 * 
 * Student st1 = new Student(1, "ABC"); Student st2 = new Student(99, "ABC");
 * Student st3 = new Student(3, "C"); Student st4 = new Student(11, "ABC");
 * Student st5 = new Student(9, "ABC"); Student st6 = new Student(2, "ABC");
 * 
 * ArrayList<Student> al = new ArrayList<>();
 * 
 * // ArrayList<Integer> al = new ArrayList<>(); // al.add(56); // al.add(0); //
 * al.add(13); // al.add(15); // al.add(5); // al.add(4); // al.add(2);
 * 
 * al.add(st1); al.add(st2); al.add(st3); al.add(st4); al.add(st5); al.add(st6);
 * System.out.println(al);
 * 
 * al.sort(Comparator.comparing(Student::getName));//:: method reference
 * student.getId();
 * 
 * // al.sort((a,b)->a.getId()-b.getId());
 * 
 * // Collections.sort(al);// al.sort(null);
 * 
 * System.out.println("After Sorting"); System.out.println(al); } }
 * 
 * 
 * 
 * 
 * 
 */

//101, Alex, Mobile, 25000
//102, Bob, Laptop, 50000
//183, Clark, Ipad, 30000
//101, Alex, Oven, 10000
//102, Bob, Fridge, 5000

//1,alex,mob,25000
//2,bob,lap,50000
//3,cl,ipad,30000
//1,alex,oven,10000
//2,bob,fridge,5000

/*
 * 
 * import java.util.*;
 * 
 * class Customer implements Comparable<Customer>{ int id; String name; String
 * item; int totalSpent; int productCount;
 * 
 * Customer(){
 * 
 * } Customer(int id,String name){ this.id=id; this.name=name;
 * this.totalSpent=0; this.productCount=0; }
 * 
 * void addPurchase(int price) { totalSpent+=price; productCount++; }
 * 
 * public String getItem() { return item; } public void setItem(String item) {
 * this.item = item; }
 * 
 * public int getId() { return id; }
 * 
 * public void setId(int id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public int getTotalSpent() { return totalSpent; }
 * 
 * public void setTotalSpent(int totalSpent) { this.totalSpent = totalSpent; }
 * 
 * public int getProductCount() { return productCount; }
 * 
 * public void setProductCount(int productCount) { this.productCount =
 * productCount; }
 * 
 * 
 * 
 * @Override public int compareTo(Customer c2) {
 * if(this.productCount!=c2.productCount) { return
 * Integer.compare(c2.productCount, this.productCount); } return
 * Integer.compare(c2.totalSpent,this.totalSpent); }
 * 
 * @Override public String toString() { return id+" "+name+" "+totalSpent; } }
 * 
 * 
 * class JavaProgramming{ public static void main(String[] args) { Scanner scan
 * = new Scanner(System.in); Map<Integer,Customer> customerMap=new HashMap<>();
 * System.out.println("enter no of customers"); int n=scan.nextInt();
 * scan.nextLine(); // Customer[] arr=new Customer[n]; for (int i = 0; i < n;
 * i++) { Customer cust = new Customer();
 * System.out.println("enter customer details"); String input=scan.nextLine();
 * String[] details=input.split(","); cust.setId(Integer.parseInt(details[0]));
 * cust.setName(details[1]); // cust.setItem(details[2]);
 * cust.setTotalSpent(Integer.parseInt(details[3].trim())); // arr[i]=cust;
 * customerMap.putIfAbsent(cust.getId(), new Customer(cust.getId(),
 * cust.getName())); Customer customer = customerMap.get(cust.getId());
 * customer.addPurchase(cust.getTotalSpent()); } List<Customer> customerList =
 * new ArrayList<>(customerMap.values()); Collections.sort(customerList);
 * 
 * // Print the sorted result System.out.println("\nSorted customer details:");
 * for (Customer customer : customerList) { System.out.println(customer); } //
 * Arrays.sort(arr); } }
 * 
 */

/*
 * 
 * import java.util.*;
 * 
 * class Customer { int id; String name; int totalSpent; int productCount;
 * 
 * // Constructor public Customer(int id, String name) { this.id = id; this.name
 * = name; this.totalSpent = 0; this.productCount = 0; }
 * 
 * // Add purchase to the customer public void addPurchase(int price) {
 * this.totalSpent += price; this.productCount++; }
 * 
 * @Override public String toString() { return id + ", " + name + ", " +
 * totalSpent; } }
 * 
 * public class JavaProgramming { public static void main(String[] args) {
 * Scanner scan = new Scanner(System.in); Map<Integer, Customer> customerMap =
 * new HashMap<>();
 * 
 * // Read input until EOF while (true) { String line = scan.nextLine().trim();
 * if (line.isEmpty()) break;
 * 
 * String[] details = line.split(","); if (details.length != 4) {
 * System.out.println("Invalid input format."); continue; }
 * 
 * int customerId = Integer.parseInt(details[0].trim()); String customerName =
 * details[1].trim(); int productPrice = Integer.parseInt(details[3].trim());
 * 
 * // Update customer data customerMap.putIfAbsent(customerId, new
 * Customer(customerId, customerName)); Customer customer =
 * customerMap.get(customerId); customer.addPurchase(productPrice); }
 * 
 * // Create a list of customers and sort by productCount (ascending), then by
 * totalSpent (descending) List<Customer> customerList = new
 * ArrayList<>(customerMap.values()); customerList.sort((c1, c2) -> { // First,
 * compare productCount in ascending order if (c1.productCount !=
 * c2.productCount) { return Integer.compare(c2.productCount, c1.productCount);
 * } // If productCount is the same, compare totalSpent in descending order
 * return Integer.compare(c2.totalSpent, c1.totalSpent); });
 * 
 * // Print the result for (Customer customer : customerList) {
 * System.out.println(customer); }
 * 
 * scan.close(); } }
 * 
 * 
 */

/*
 * 
 * 
 * //mock Test 14-12-2024
 * 
 * //apple //pear //banana //orange import java.util.Arrays; import
 * java.util.Comparator; import java.util.Scanner; class JavaProgramming {
 * public static void main(String[] args) { Scanner scan = new
 * Scanner(System.in); System.out.println("Enter the number of fruits");
 * 
 * int n=scan.nextInt(); String[] a=new String[n];
 * System.out.println("Enter  fruit names"); for(int i=0;i<a.length;i++) {
 * a[i]=scan.next(); }
 * 
 * //uses timSort algorithm to sort the integers Arrays.sort(a,new
 * Comparator<String>(){ //sort(T[] a, Comparator<? super T> c)
 * 
 * @Override public int compare(String s1, String s2) {
 * if(s1.length()!=s2.length()) { return
 * Integer.compare(s1.length(),s2.length()); } else { return s1.compareTo(s2); }
 * }
 * 
 * });
 * 
 * for(int i=0;i<a.length;i++) { System.out.println(a[i]); } } }
 * 
 * 
 * 
 * 
 */

/*
 * 
 * 
 * //rotating arrays class JavaProgramming{ static void rotateRight(int[] a,int
 * k) { k=k%a.length; int[] res=new int[a.length]; for(int i=0;i<a.length;i++) {
 * res[(i+k)%a.length]=a[i]; } System.out.print(k+"->"); for(int
 * i=0;i<res.length;i++) { System.out.print(res[i]+" "); } System.out.println();
 * } private static void rotateLeft(int[] a, int k) { int[] res=new
 * int[a.length]; for(int i=0;i<a.length;i++) {
 * res[(i-k+a.length)%a.length]=a[i]; } System.out.print(k+"->"); for(int
 * i=0;i<res.length;i++) {
 * 
 * System.out.print(res[i]+" "); } System.out.println();
 * 
 * } public static void main(String[] args) { int[] a= {1,2,3,4,5};
 * System.out.println("K->Rotate/Move Right"); for(int i=0;i<a.length;i++) {
 * rotateRight(a,i); } System.out.println("\nK->Rotate/Move left "); for(int
 * i=0;i<a.length;i++) { rotateLeft(a,i); } } }
 * 
 */

/*
 * import java.util.*;
 * 
 * public class JavaProgramming { public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * 
 * // Reading the length of both arrays int n = sc.nextInt(); int m =
 * sc.nextInt();
 * 
 * int[] a = new int[n]; int[] b = new int[m];
 * 
 * // Reading elements into array a for (int i = 0; i < n; i++) { a[i] =
 * sc.nextInt(); }
 * 
 * // Reading elements into array b for (int i = 0; i < m; i++) { b[i] =
 * sc.nextInt(); }
 * 
 * // Output the median of the two arrays
 * System.out.println(findMedianSortedArrays(a, b)); }
 * 
 * public static double findMedianSortedArrays(int[] a, int[] b) { // Ensure a
 * is the smaller array if (a.length > b.length) { return
 * findMedianSortedArrays(b, a); }
 * 
 * int n = a.length, m = b.length; int low = 0, high = n;
 * 
 * while (low <= high) { int partitionA = (low + high) / 2; int partitionB = (n
 * + m + 1) / 2 - partitionA;
 * 
 * int maxLeftA = (partitionA == 0) ? Integer.MIN_VALUE : a[partitionA - 1]; int
 * minRightA = (partitionA == n) ? Integer.MAX_VALUE : a[partitionA];
 * 
 * int maxLeftB = (partitionB == 0) ? Integer.MIN_VALUE : b[partitionB - 1]; int
 * minRightB = (partitionB == m) ? Integer.MAX_VALUE : b[partitionB];
 * 
 * // If we found the correct partition if (maxLeftA <= minRightB && maxLeftB <=
 * minRightA) { // If the combined length is odd, return the maximum of the left
 * side if ((n + m) % 2 == 0) { return (Math.max(maxLeftA, maxLeftB) +
 * Math.min(minRightA, minRightB)) / 2.0; } else { // If even, return the
 * average of the two middle elements return Math.max(maxLeftA, maxLeftB); } }
 * else if (maxLeftA > minRightB) { // If partitionA is too big, move left high
 * = partitionA - 1; } else { // If partitionA is too small, move right low =
 * partitionA + 1; } }
 * 
 * throw new IllegalArgumentException("Input arrays are not sorted."); } }
 * 
 * 
 * 
 * //class JavaProgramming { // public static void main(String[] args) { //
 * System.out.println(7/2); // } //}
 * 
 */

/*
 * 
 * 
 * //static class Demo{
 * 
 * static int a;
 * 
 * static { System.out.println("Hi"); } static void disp() { int b; }
 * 
 * } class JavaProgramming { public static void main(String[] args) {
 * System.out.println("Hello"); new Demo(); } }
 * 
 */

/*

import java.util.*;

class JavaProgramming {
	public static void main(String[] args) {
		String s = "whatsapp";
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < s.length(); i++) {
			int c = map.getOrDefault(s.charAt(i), 0);
			map.put(s.charAt(i), c + 1);
		}

		System.out.println(map);
		Collection<Character> set = map.keySet();

		for (Character ch : set) {
			int val = map.get(ch);
			if (val > 1) {
				System.out.println(ch + ":" + val);
			}
		}
	}
}


*/
//
//import java.util.Scanner;
//
//public class JavaProgramming {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        // Read N
//        int N = scanner.nextInt();
//
//        // Arrays A, B, and C
//        int[] A = new int[N];
//        int[] B = new int[N - 1];
//        int[] C = new int[N - 2];
//
//        // Read Array A
//        for (int i = 0; i < N; i++) {
//            A[i] = scanner.nextInt();
//        }
//
//        // Read Array B
//        for (int i = 0; i < N - 1; i++) {
//            B[i] = scanner.nextInt();
//        }
//
//        // Read Array C
//        for (int i = 0; i < N - 2; i++) {
//            C[i] = scanner.nextInt();
//        }
//
//        // Find X (Element in A but not in B)
//        long sumA = 0, sumB = 0, sumC = 0;
//
//        for (int num : A) sumA += num;
//        for (int num : B) sumB += num;
//        for (int num : C) sumC += num;
//
//        long X = sumA - sumB; // Missing from B
//        long Y = sumB - sumC; // Missing from C
//
//        // Print the results
//        System.out.println(X);
//        System.out.println(Y);
//
//        scanner.close();
//    }
//}
//
//
//public class JavaProgramming {
//
//    public static int getMaxDeletions(String s) {
//        // Step 1: Count the occurrences of each direction
//        int countU = 0, countD = 0, countL = 0, countR = 0;
//
//        for (char c : s.toCharArray()) {
//            switch (c) {
//                case 'U':
//                    countU++;
//                    break;
//                case 'D':
//                    countD++;
//                    break;
//                case 'L':
//                    countL++;
//                    break;
//                case 'R':
//                    countR++;
//                    break;
//            }
//        }
//
//        // Step 2: Calculate the net movements that must be kept
//        int verticalMovement = Math.abs(countU - countD);  // Remaining vertical movement after canceling
//        int horizontalMovement = Math.abs(countL - countR);  // Remaining horizontal movement after canceling
//
//        // Step 3: The number of movements that need to be kept is the sum of remaining movements
//        int minimalMoves = verticalMovement + horizontalMovement;
//
//        // Step 4: The maximum deletions is the total length of the string minus the minimal required moves
//        int deletions = s.length() - minimalMoves;
//
//        // Step 5: Return the number of deletions
//        return deletions;
//    }
//
//    public static void main(String[] args) {
//        // Example test cases
//        System.out.println(getMaxDeletions("RUDRL"));  // Output: 4
//        System.out.println(getMaxDeletions("RRR"));    // Output: 0
//    }
//}

//import java.util.*;
//
//public class JavaProgramming extends Exception {
//   
//    public static void main(String[] args) {
//        String[] passwords = {"lpohsktrkr", "nknpmnkurp", "mnoazheszh", "mnoazheszh", "lpohsktrkr"};
//        int k = 1;
//        List<String> result = getRegistrationStatus(passwords, k);
//        for (String status : result) {
//            System.out.println(status);
//        }
//    }
//
//	private static List<String> getRegistrationStatus(String[] passwords, int k) {
//		HashMap<String, Integer> passCount = new HashMap<String,Integer >();
//		ArrayList<String> resultList = new ArrayList<String>();
//		
//		for (String password : passwords) {
//			passCount.put(password, passCount.getOrDefault(password,0)+1);
//			if(passCount.get(password)>k) {
//				resultList.add("reject");
//			}
//			else {
//				resultList.add("Accept");
//				
//			}
//		}
//		
//		
//		return resultList;
//	}
//}
