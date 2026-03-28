
class Dem{
	static void method1(){
		System.out.println("method1");
	}
	
	
	static void method2(){
		System.out.println("method2");
	}
	
	 void method3(){
			System.out.println("method3");
		}
}


public  class Demo999 {
	
	
	
	public static void main(String[] args) {
//		System.out.println("JVM call");
		
		
		Dem d = new Dem();
		
		
		Dem.method1();
		Dem.method2();
		
		
		d.method3();
		
		
		
	}
	
	
	
	
	
	
	
}


