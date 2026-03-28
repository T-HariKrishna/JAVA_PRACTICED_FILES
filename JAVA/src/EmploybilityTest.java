
//import java.util.*;
//
//class Product {
//    int productId;
//    String productName;
//    int productPrice;
//    double productRating;
//    String productBrand;
//    int productDiscount;
//
//    public Product(int productId, String productName, int productPrice, double productRating, String productBrand, int productDiscount) {
//        this.productId = productId;
//        this.productName = productName;
//        this.productPrice = productPrice;
//        this.productRating = productRating;
//        this.productBrand = productBrand;
//        this.productDiscount = productDiscount;
//    }
//
//    @Override
//    public String toString() {
//        return productId + "," + productName + "," + productPrice + "," + productRating + "," + productBrand + "," + productDiscount;
//    }
//}
//
//public class EmploybilityTest {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = Integer.parseInt(sc.nextLine());
//        List<Product> products = new ArrayList<>();
//
//        for (int i = 0; i < n; i++) {
//            String[] productDetails = sc.nextLine().split(",");
//            int productId = Integer.parseInt(productDetails[0]);
//            String productName = productDetails[1];
//            int productPrice = Integer.parseInt(productDetails[2]);
//            double productRating = Double.parseDouble(productDetails[3]);
//            String productBrand = productDetails[4];
//            int productDiscount = Integer.parseInt(productDetails[5]);
//
//            products.add(new Product(productId, productName, productPrice, productRating, productBrand, productDiscount));
//        }
//
//        int criteria = Integer.parseInt(sc.nextLine());
//
//        switch (criteria) {
//            case 1:
//                products.sort(Comparator.comparingInt(p -> p.productPrice));
//                break;
//            case 2:
//                products.sort((p1, p2) -> Double.compare(p2.productRating, p1.productRating));
//                break;
//            case 3:
//                products.sort(Comparator.comparing(p -> p.productBrand));
//                break;
//            case 4:
//                products.sort((p1, p2) -> Integer.compare(p2.productDiscount, p1.productDiscount));
//                break;
//            default:
//                System.out.println("Invalid sorting criteria.");
//                return;
//        }
//
//        for (Product p : products) {
//            System.out.println(p);
//        }
//
//        sc.close();
//    }
//}



/*


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


class Product {
	int productId;
	String productName;
	int productPrice;
	double productRating;
	String productBrand;
	int productDiscount;

	public Product() {
		// TODO Auto-generated constructor stub


}

	public Product(int productId, String productName, int productPrice, double productRating, String productBrand,
			int productDiscount) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
		this.productRating = productRating;
		this.productBrand = productBrand;
		this.productDiscount = productDiscount;
	}

	@Override
	public String toString() {
		return productId + " " + productName + " " + productPrice
				+ " " + productRating + " " + productBrand + " "
				+ productDiscount;
	}
	
}

class EmploybilityTest{
	
	public static void main(String[] args) {
		System.out.println("Enter no of products");
		Scanner sc=new Scanner(System.in);
		
		
		int n=sc.nextInt();
		sc.nextLine();
		
		List<Product> products = new ArrayList<Product>();
		
		for (int i = 0; i < n; i++) {
			
			String[] productDetails = sc.nextLine().split(",");
			
			 int productId = Integer.parseInt(productDetails[0]);
	            String productName = productDetails[1];
	            int productPrice = Integer.parseInt(productDetails[2]);
	            double productRating = Double.parseDouble(productDetails[3]);
	            String productBrand = productDetails[4];
	            int productDiscount = Integer.parseInt(productDetails[5]);
	            
	            products.add(new Product(productId, productName, productPrice, productRating, productBrand, productDiscount));
	            
		}
		
		
		int option=sc.nextInt();
		switch (option) {
		case 1: {
			products.sort((p1, p2) -> Integer.compare(p1.productPrice, p2.productPrice));

//			products.sort(Comparator.comparingInt(p->p.productPrice));	
			
			break;
			
		}
		case 2: {
			products.sort((p1,p2)->Double.compare(p2.productRating, p1.productRating));
			break;
		}
		case 3:{
			products.sort(Comparator.comparing(p->p.productBrand));
			break;
		}
		case 4:{
			products.sort((p1,p2)->Integer.compare(p1.productDiscount, p2.productDiscount));
		}
		default:
			 System.out.println("Invalid sorting criteria.");
             return;	
		}
		
		
		for(Product p:products) {
			System.out.println(p);
		}
		
		sc.close();
	}
	
}

*/


/*
//mock Test 14-12-2024

//apple
//pear
//banana
//orange
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
class JavaProgramming {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number of fruits");
		
		int n=scan.nextInt();
		String[] a=new String[n];
		System.out.println("Enter  fruit names");
		for(int i=0;i<a.length;i++) {
			a[i]=scan.next();
		}
		
		//uses timSort algorithm to sort the integers
		Arrays.sort(a,new Comparator<String>(){ //sort(T[] a, Comparator<? super T> c)

			@Override
			public int compare(String s1, String s2) {
				if(s1.length()!=s2.length()) {
					return Integer.compare(s1.length(),s2.length());
				}
				else {
					return s1.compareTo(s2);
				}
			}
			
		});
		
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
}




*/

//class EmploybilityTest{
//	
//	
//	static boolean checkPrime(int n) {
//		if(n<=1) {
//			return false;
//		}
//		if(n==2 || n==3) {
//			return true;
//		}
//		if(n%2==0 || n%3==0) {
//			return false;
//		}
//		
//		for(int i=5;i*i<=n;i=i+6) {
//			if(n%i==0 || n%(i+2)==0) {
//				return false;
//			}
//		}
//		return true;
//	}
//	public static void main(String[] args) {
//		int[] a= {8 ,10 ,12 ,14 ,15};
//		
//		int st=0;
//		int end=0;
//		int c=0;
//		int max_c=0;
//		
//		
//		
//		
//		for(int i=0;i<a.length;i++) {
//			System.out.println(a[i] +" is prime "+checkPrime(a[i]));
//		}
//		for(int i=0;i<a.length;i++) {
//			if(checkPrime(a[i])) {
//				c++;
//				
//			}else {
//				
//				c=0;
//			}
//			if(c>max_c) {
//				max_c=c;
//				end=i;
//			}
//			
//		}
//		if(max_c==0) {
//			System.err.println("No prime subarray found");
//			return;
//		}
//		
//		
//		st=end-max_c+1;
//		System.out.println("st="+st +" end="+end+ " maxc="+max_c);
//		for(int i=st;i<=end;i++) {
//			System.out.println(a[i]);
//		}
//		
//	}
//}


/*
class EmploybilityTest {
	public static String solution(String S, String T) {
		if (S.equals(T))
			return "EQUAL";

		if (T.length() == S.length() + 1 && T.substring(1).equals(S))
			return "ADD " + T.charAt(0);

		if (S.length() == T.length()) {
			int diff = 0;
			char c1 = 0, c2 = 0;
			for (int i = 0; i < S.length(); i++) {
				if (S.charAt(i) != T.charAt(i)) {
					diff++;
					c1 = S.charAt(i);
					c2 = T.charAt(i);
				}
			}
			if (diff == 1)
				return "REPLACE " + c1 + " " + c2;

			for (int i = 0; i < S.length(); i++) {
				for (int j = i + 1; j < S.length(); j++) {
					String moved = move(S, i, j);
					if (moved.equals(T))
						return "MOVE " + S.charAt(i);
				}
			}
		}

		return "IMPOSSIBLE";
	}

	private static String move(String s, int from, int to) {
		char c = s.charAt(from);
		return s.substring(0, from) + s.substring(from + 1, to) + c + s.substring(to);
	}

	public static void main(String[] args) {
		System.out.println(solution("gain","again"));
		System.out.println(solution("test","tent"));
		System.out.println(solution("beans","banes"));
		System.out.println(solution("o","odd"));
	}
}


*/








//class EmploybilityTest {
//    public static String solution(String digits) {
//        int count1 = 0, count2 = 0;
//        for (char c : digits.toCharArray()) {
//            if (c == '1') count1++;
//            else if (c == '2') count2++;
//        }
//
//        // Make counts even
//        int remove1 = count1 % 2;
//        int remove2 = count2 % 2;
//
//        StringBuilder sb = new StringBuilder();
//
//        for (char c : digits.toCharArray()) {
//            if (c == '1' && remove1 > 0) {
//                remove1--;
//                continue;
//            }
//            if (c == '2' && remove2 > 0) {
//                remove2--;
//                continue;
//            }
//            sb.append(c);
//        }
//
//        return sb.toString();
//    }
//    
//    
//    public static void main(String[] args) {
//		System.out.println(solution("121212"));
//		System.out.println(solution("2121122"));
//		System.out.println(solution("1111"));
//		System.out.println(solution("121212"));
//	}
//}

//class EmploybilityTest {
//    public static  String solution(String digits) {
//        int count1 = 0, count2 = 0;
//        for (char c : digits.toCharArray()) {
//            if (c == '1') count1++;
//            else if (c == '2') count2++;
//        }
//
//        // Digits to remove to make counts even
//        int rem1 = count1 % 2;
//        int rem2 = count2 % 2;
//
//        StringBuilder sb = new StringBuilder();
//        for (char c : digits.toCharArray()) {
//            if (c == '2' && rem2 > 0) {
//                rem2--;
//                continue;
//            }
//            if (c == '1' && rem1 > 0) {
//                rem1--;
//                continue;
//            }
//            sb.append(c);
//        }
//
//        return sb.toString();
//    }
//
//    public static void main(String[] args) {
////        Solution s = new Solution();
//        System.out.println(solution("121212"));  // should print "2121"
////        System.out.println(solution("121212"));
////		System.out.println(solution("2121122"));
////		System.out.println(solution("1111"));
////		System.out.println(solution("121212"));
////	
//    }
//}
//
//


//class EmploybilityTest {
//    public String solution(String digits) {
//        int count1 = 0, count2 = 0;
//        for (char c : digits.toCharArray()) {
//            if (c == '1') count1++;
//            else if (c == '2') count2++;
//        }
//
//        boolean remove1 = count1 % 2 != 0;
//        boolean remove2 = count2 % 2 != 0;
//
//        StringBuilder result = new StringBuilder();
//        boolean removed1 = false;
//        boolean removed2 = false;
//
//        for (char c : digits.toCharArray()) {
//            if (c == '1' && remove1 && !removed1) {
//                removed1 = true;
//                continue;
//            }
//            if (c == '2' && remove2 && !removed2) {
//                removed2 = true;
//                continue;
//            }
//            result.append(c);
//        }
//
//        return result.toString();
//    }
//
//    public static void main(String[] args) {
//        EmploybilityTest s = new EmploybilityTest();
//        System.out.println(s.solution("121212")); // 2121
//        System.out.println(s.solution("121122")); // 22122
//        System.out.println(s.solution("1111"));   // 1111
//    }
//}








class EmploybilityTest {
	public static void main(String[] args) {

	}
}












