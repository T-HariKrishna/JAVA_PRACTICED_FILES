

//public class programming {
//    public static int isValidString(String str) {
//        // Check if string is empty
//        if (str.length() == 0) {
//            return 0;
//        }
//
//        // Check first character (must be a letter)
//        char firstChar = str.charAt(0);
//        if (!(Character.isLetter(firstChar))) {
//            return 0;
//        }
//
//        // Check last character (must be a digit)
//        char lastChar = str.charAt(str.length() - 1);
//        if (!(Character.isDigit(lastChar))) {
//            return 0;
//        }
//
//        // If all conditions pass, return 1 (valid)
//        return 1;
//    }
//
//    public static void main(String[] args) {
//        // Test cases
//        System.out.println(isValidString("A123")); // 1 (Valid)
//        System.out.println(isValidString("bB9")); // 1 (Valid)
//        System.out.println(isValidString("9test")); // 0 (Invalid - starts with a number)
//        System.out.println(isValidString("A@12")); // 0 (Invalid - contains special character)
//        System.out.println(isValidString("Hello1")); // 1 (Valid)
//        System.out.println(isValidString("A9")); // 0 (Invalid - must end with a number)
//    }
//}


//import java.util.regex.*;
//
//public class programming {
//    public static int isValidString(String str) {
//        String regex = "^[A-Za-z][A-Za-z0-9]*[0-9]$";
//        
//        boolean pattern1 = Pattern.matches(regex, str);
//        
////        Pattern pattern = Pattern.compile(regex);
////        Matcher matcher = pattern.matcher(str);
////        return matcher.matches() ? 1 : 0;
//        
//        return pattern1?1:0;
//    }
//
//    public static void main(String[] args) {
//        // Test cases
//        System.out.println(isValidString("A3")); // 1 (Valid)
//        System.out.println(isValidString("bB9")); // 1 (Valid)
//        System.out.println(isValidString("9test")); // 0 (Invalid - starts with a number)
//        System.out.println(isValidString("A@12")); // 0 (Invalid - contains special character)
//        System.out.println(isValidString("Hello1")); // 1 (Valid)
//        System.out.println(isValidString("A")); // 0 (Invalid - must end with a number)
//        System.out.println(isValidString("A&")+"HELLO"); // 0
//        
//    }
//}





//class StartGreaterThanEnd extends Exception{
//	public StartGreaterThanEnd() {
//		super("Start Greater Than End");
//	}
//}
//
//class StartEqualsThanEnd extends Exception{
//	public StartEqualsThanEnd() {
//		super("Start Equals Than End");
//	}
//}
//class NegativeInteger extends Exception{
//	public NegativeInteger() {
//		super("Negative Integer");
//	}
//}
//
//
//public class programming {
//	public static void main(String[] args) throws Exception {
//		int a=2,b=6;
//		System.out.println("heloo");
//		if(a<0 || b<0) {
//			throw new NegativeInteger();
//		}
//		
//		if(a==b ) {
//			throw new StartEqualsThanEnd();
//		}
//		
//		if(a>b ) {
//			throw new StartGreaterThanEnd();
//		}
//		
//		int sum=0;
//		if(a<b) {
//			
//			for (int i = a; i <=b; i++) {
//				sum+=i;
//			}
//		}
//		System.out.println(sum);
//	}
//}


//public class programming {
//
//	public static void main(String[] args) {
//		int[] a= {1,2,2,3};
//		int size=3;
//		
//		for (int i = 0; i <= a.length-size; i++) {
//			int c=1;
//			for (int j = i; j <i+size-1; j++) {
//				if(a[j]!=a[j+1]  ) {
//					c++;
//				}
//			}
//			System.out.println(c);
//			
//		}
//	}
//}


//import java.util.Scanner;
//
//public class programming {
//
//	public static void main(String[] args) {
//		int a=4,b=5,c=6,d=8;
//			int res=(a>b?a:b)>(c>d?c:d)?(a>b?a:b):(c>d?c:d);
//			System.out.print("\n\n");
//			System.out.println(res);
//			
//	}
//}





//import java.util.*;
//public class programming {
//
//	public static void main(String[] args) {
//		int[] a= {2,-1,3,2,1,-1,0};
//		
//		int ne=0,po=0;
//		
//		while(ne<a.length && po<a.length) {
//			if(a[ne]!=-1) {
//				int temp=a[po];
//				a[po]=a[ne];
//				a[ne]=temp;
//				ne++;
//				po++;
////				System.out.println(po+ " "+ne);
//			}
//			else {
////				System.err.println(ne);
//				ne++;
//			}
//		}
//		
//		for (int i = 0; i < a.length; i++) {
//			System.out.print(a[i]+" ");
//		}
//	}
//}


/*
import java.util.*;
public class programming {

	public static void main(String[] args) {
		int[] a= {2,-1,3,2,1,-1,0};
		
		int ne=a.length-1,po=a.length-1;
		
		while(ne>=0 && po>=0) {
			if(a[ne]!=-1) {
				int temp=a[po];
				a[po]=a[ne];
				a[ne]=temp;
				ne--;
				po--;
//				System.out.println(po+ " "+ne);
			}
			else {
//				System.err.println(ne);
				ne--;
			}
		}
		
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
	}
}

*/



/*
public class programming {

	public static void main(String[] args) {
		String s="hari";
		String rev="";
		
		for (int i = 0; i < s.length(); i++) {
			rev=s.charAt(i)+rev;	
		}
		
		System.out.println(rev);
		
		
	}
}

*/

/*


import java.util.*;
public class programming {

	public static void main(String[] args) {
		int [] a= {1,2,2,2,7,7,7,8};
		LinkedHashMap<Integer, Integer> map = new LinkedHashMap<Integer,Integer>();
		
		for (int i = 0; i < a.length; i++) {
			map.put(a[i], map.getOrDefault(a[i], 0)+1);
		}
		
		System.out.println(map);
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			int key = entry.getKey();
			int val = entry.getValue();
			System.out.println(key+" - "+val);
			
		}
		
		System.out.println();
		Set<Integer> keySet = map.keySet();
		for (Integer key : keySet) {
			int val=map.get(key);
			System.out.println(key+" - "+val);
		}
	}
}


*/
/*


//primes methods
public class programming {
	
    static boolean isPrime(int n) { 
    	for(int i=2;i<n;i++) {
			if(n%i==0) {
				return false;
			}
			
		}
		return true;

    }
    
    static boolean isPrimeOptimized(int n) { 
    	
    	if(n<=1) {
    		return false;
    	}
    	
    	if(n==2 || n==3) {
    		return true;
    	}
    	if(n%2==0 || n%3==0) {
    		return false;
    	}
    	
    		
    	for(int i=5;i*i<=n;i=i+6) {
			if((n%i==0) || (n%(i+2)==0)) {
				return false;
			}
			
		}
		return true;

    }
    
    
    
    
    static void isPrimeMoreOptimized(int n) {
		boolean[] prime=new boolean[n+1];
		
		for(int i=2;i<=n;i++) {
			if(prime[i]==false) {
				for (int j = i*i; j <=n ; j=j+i) {
					prime[j]=true;
				}
			}
		}
		
		for(int i=2;i<=n;i++) {
			if(prime[i]==false) {
				System.out.println(i);
			}
		}
    	
    	

    }

    private static void firstNPrimeNumbers(int n) {
    	int c=0;
    	for(int i=0;c<n;i++) {
    		if(isPrimeOptimized(i)) {
    			c++;
    			System.out.println(i);
    		}
    	}
    	
    	
    }

    private static void primeNumsBetweenAandB(int a,int b) {
		for(int i=a;i<=b;i++) {
			if(isPrimeOptimized(i)) {
				System.out.println(i);
			}
		}
	}

    
    public static void main(String[] args) {
//	
//		int n=15;
		
//		for (int i = 2; i <=n; i++) {
//			if(isPrimeOptimized(i)) {
//				System.out.println(i+" ");
//			}
//		}
//		
//		
//		isPrimeMoreOptimized(n);

//    	firstNPrimeNumbers(n);

    	int a=10,b=20;
		primeNumsBetweenAandB(a,b);
		
		
		
		
		
	}

	
}

*/


/*
import java.util.Scanner;

public class programming {
	
	static Scanner scan=new Scanner(System.in);
	
	private static void multiplesOfNTillM(int m, int n) {
		for(int i=10;i<=m;i++) {
			if(i%n==0) {
				System.out.println(i);
			}
		}
	}

	private static int arraySum(int[] a) {
		
		int sum=0;
		
		for (int i = 0; i < a.length; i++) {
			sum+=a[i];
		}
		
		return sum;
	}
	
	private static int maxArraySum(int[] a) {
		int sum=0;
		
		int maxSum=Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			sum+=a[i];
		}
//		System.out.println(sum);
		for (int i = 0; i < a.length; i++) {
			if(maxSum<sum-a[i]) {
				maxSum=sum-a[i];
			}
		}
		
		return maxSum  ;
	}

	
	public static void main(String[] args) {
//		int m=30,n=10;
//		multiplesOfNTillM(m,n);
	
		int[] a= {1,2,3,4,5};
//		for (int i = 0; i < a.length; i++) {
//			a[i]=scan.nextInt();
//		}
//		System.out.println(arraySum(a));
		
		
		System.out.println(maxArraySum(a));
	}

	
}

*/




/*

//Jagged array where each row has unequal columns 


 import java.util.Scanner;

public class UserInputJaggedArray3D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Getting the size for the 3D array dimensions
        System.out.print("Enter the number of blocks (first dimension): ");
        int blocks = scanner.nextInt();

        // Declare the 3D jagged array
        int[][][] jaggedArray = new int[blocks][][];

        // Initialize the blocks with user-defined sizes
        for (int i = 0; i < blocks; i++) {
            System.out.print("Enter the number of rows for block " + (i + 1) + ": ");
            int rows = scanner.nextInt();
            jaggedArray[i] = new int[rows][];

            // Initialize each row of the current block with user input for columns
            for (int j = 0; j < rows; j++) {
                System.out.print("Enter the number of columns for row " + (j + 1) + " in block " + (i + 1) + ": ");
                int columns = scanner.nextInt();
                jaggedArray[i][j] = new int[columns];

                // Populate the row with user input values
                for (int k = 0; k < columns; k++) {
                    System.out.print("Enter value for jaggedArray[" + i + "][" + j + "][" + k + "]: ");
                    jaggedArray[i][j][k] = scanner.nextInt();
                }
            }
        }

        // Printing the 3D jagged array with user-defined values
        System.out.println("\n3D Jagged Array Contents:");
        for (int i = 0; i < jaggedArray.length; i++) {
            System.out.println("Block " + (i + 1) + ":");
            for (int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print("Row " + (j + 1) + ": ");
                for (int k = 0; k < jaggedArray[i][j].length; k++) {
                    System.out.print(jaggedArray[i][j][k] + " ");
                }
                System.out.println(); // New line after each row
            }
            System.out.println(); // New line after each block
        }

        // Close scanner to prevent memory leak
        scanner.close();
    }
}

 
 
*/

/*


import java.util.*;
/*import java.util.Scanner;

public class programming {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int N = sc.nextInt();

// implement your logic here

		int[] a=new int[N]; for (int i=0;i<a.length;i++)

		{ a[i]=sc.nextInt();

		}

		System.out.println("Before Swapping:"); for (int i=1;i<=a.length;i++)

		{ System.out.print(i+" ");

		}

		System.out.println();

		System.out.println("After Swapping:"); for (int i=1;i<=a.length;i++)

		{

			if (i%2!=0)

			{

				if (i!=N)

				{
					System.out.print((i+1)+" ");
				}
				


				else{
					System.out.print(i); }
				}



		else{ 
			System.out.print((i-1)+" ");
		}

		}

	}
}
*/

/*
import java.util.Scanner;

public class programming {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // Size of the array

        int[] a = new int[N];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt(); // Read each element into the array
        }

        // Print array before swapping
        System.out.println("Before Swapping:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        // Swap adjacent elements
        for (int i = 0; i < a.length - 1; i += 2) {
            // Swap elements at index i and i+1
            int temp = a[i];
            a[i] = a[i + 1];
            a[i + 1] = temp;
        }

        // Print array after swapping
        System.out.println("After Swapping:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
*/

/*
public class programming {

    public static void main(String[] args) {
        int limit = 100;  // Define the limit up to which you want to find primes
        
  
        
        System.out.println("Digit sum primes up to " + limit + ":");
        printDigitSumPrimes(limit);
    }

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num <= 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) return false;
        }
        return true;
    }


    // Function to calculate the sum of digits of a number
    public static int digitSum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    // Function to print numbers up to a given limit whose digit sum is a prime number
    public static void printDigitSumPrimes(int limit) {
        for (int i = 2; i <= limit; i++) {
            int sum = digitSum(i);
            if (isPrime(sum)) {
                System.out.print(i + " ");
            }
        }
    }
}
*/

/*
//1.element occurrences
public class programming {
    public static void main(String[] args) {
    	int[] a= {1,2,2,3,3,4,4,4};
    	int c=1;
    	 for (int i = 0; i < a.length-1; i++) 
    	 {
             if (a[i]==a[i+1])
             {
            	 c++;
             }
             else
             {
            	 System.out.println(a[i]+"->"+c);
            	 c=1;
             }
         }
    	 System.out.print(a[a.length-1] + "->"+c);
    }
}
*/

/*
//2.Print all the  elements without repeating 
public class programming {
    public static void main(String[] args) {
    	int[] a= {1,2,2,3,3,4,4,4};//output= 1 2 3 4 
    	int c=1;
    	 for (int i = 0; i < a.length-1; i++) 
    	 {
             if (a[i]!=a[i+1])
             {
            	 System.out.print(a[i]+" ");
               	  
             }
         }
    	 System.out.print(a[a.length-1] + " ");  	 
    }
}

*/

/*
// 3.repeating elements
public class programming {
    public static void main(String[] args) {
    	int[] a= {1,2,2,3,3,4,4,4};//output= 2 3 4 
    	int c=1;
    	boolean yeah=false;
    	 for (int i = 0; i < a.length-1; i++) 
    	 {
             if (a[i]==a[i+1])
             {
            	 c++;
            	 yeah=true;
             }
             else
             { 
            	 if(c>1)
            	 {
            		 System.out.print(a[i]+" ");
                	 c=1; 
                	 
            	 }
             }
         }
    	 if(c>1)
    	 {
    		 System.out.print(a[a.length-1]+" " );
    	 }
    	 if(!yeah)
    	 {
    		 System.out.print("-1");
    	 }
    	 
    }
}
*/

/*
//count unique ones
public class programming {
    public static void main(String[] args) {
    	int[] a= {1,2,2,3,3,4,4,4};
    	int c=1;
    	int unique_count=0;
    	 for (int i = 0; i < a.length-1; i++) 
    	 {
    		 
             if (a[i]==a[i+1])
             {
            	 c++;
             }
             else
             { 
            	 if(c==1)
            	 {
            		 System.out.print("unique elements="+a[i]+" ");
                	 c=1; 
                	 unique_count++;
            	 }
             }
         }
    	 if(c==1)
    	 {
    		 System.out.println("unique elements="+a[a.length-1]);
    	 }
    	 System.out.println();
    	 System.out.println("unique_count="+unique_count);
    }
}
*/
/*
import java.util.Scanner;

public class programming {
    
    static int[] mergeArrays(int[] a, int[] b) {
        int i = 0, j = 0, k = 0;
        int[] res = new int[a.length + b.length];
        
        // Merging the arrays
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                res[k++] = a[i++];
            } else {
                res[k++] = b[j++];
            }
        }
        
        // Copy remaining elements of array 'a'
        while (i < a.length) {
            res[k++] = a[i++];
        }
        
        // Copy remaining elements of array 'b'
        while (j < b.length) {
            res[k++] = b[j++];
        }
        
        return res;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking inputs for array sizes
        int m = scanner.nextInt();
        int n = scanner.nextInt();

        int[] a = new int[m];
        int[] b = new int[n];

        // Taking input for the elements of array 'a'
        for (int i = 0; i < a.length; i++) {
            a[i] = scanner.nextInt();
        }

        // Taking input for the elements of array 'b'
        for (int i = 0; i < b.length; i++) {
            b[i] = scanner.nextInt();
        }

        // Merging the arrays
        int[] res = mergeArrays(a, b);

        // Printing the result array
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }

        scanner.close();
    }
}
*/
/*
//longest sub string
public class programming {
	
	public static void main(String[] args) {
		String s= "tapacademy";
		String temp="" ;
		String res="";
		int c=0;
		int res_c=0;
		for(int i=0;i<s.length();i++)
		{
			temp="";
			c=0;
			for(int j=i;j<s.length();j++)
			{
				if(temp.indexOf(s.charAt(j))==-1)
				{
					c++;
					temp+=s.charAt(j);
				}
				else {
					break;
				}
			}
			if(temp.length()>res.length())
			{
				res=temp;
				res_c=c;
			}
		}
		System.out.println(res+" and - > "+" len is "+res_c);
	}
}

*/

//Maps

/*
//freQuency of characters
import java.util.*;
public class programming {
	
	public static void main(String[] args) {
		String s="HAri krishna";
	    LinkedHashMap<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	    for (int i = 0; i < s.length(); i++) {
	    	char ch=s.charAt(i);
			if(map.containsKey(ch)) {
				int c=map.get(ch);
				map.put(ch, c+1);
			}
			else {
				map.put(ch, 1);
			}
		}
	    
	    Set<Character> set=map.keySet();
	    for(Character key:set) {
	    	int val=map.get(key);
	    	System.out.println(key+":"+val+" ");
	    }
	    
	}
	
}
*/
/*
//No.of pairs present in the array
import java.util.*;
public class programming {
	
	public static void main(String[] args) {
		int[] a= {3,1,7,7,1,7,7,1,4,3};
	    LinkedHashMap<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
	    for (int i = 0; i < a.length; i++) {
	    	
			if(map.containsKey(a[i])) {
				int c=map.get(a[i]);
				map.put(a[i], c+1);
			}
			else {
				map.put(a[i], 1);
			}
		}
	    System.out.println(map);
	    
	    Collection<Integer> set=map.values();//if duplicates present use collection class
	    int sum=0;
	    for(Integer v:set) {
	    	sum+=v/2;
	    }
	    System.out.println(sum);
	    
//	    Set<Integer> set=map.keySet();
//	    for(Integer key:set) {
//	    	int val=map.get(key);
//	    	val=val/2;
//	    	System.out.println(key+":"+val+" ");
//	    }
	    
	}
	
}
*/

/*
//freQuency of words
import java.util.*;
public class programming {
	
	public static void main(String[] args) {
		String s="leads to fear leads to fear leads to fear leads to fear";
		LinkedHashMap<String,Integer> map=new LinkedHashMap<String,Integer>();
		String[] a=s.split(" ");
		for (int i = 0; i < a.length; i++) {
//			if(map.containsKey(a[i])) {
//				int c=map.get(a[i]);
//				map.put(a[i], c+1);
//			}
//			else {
//				map.put(a[i], 1);
//			}
			
			int c=map.getOrDefault(a[i],0);
			map.put(a[i], c+1);
		}
		
		 Set<String> set=map.keySet();
		    for(String key:set) {
		    	int val=map.get(key);
		    	
		    	System.out.println(key+":"+val+" ");
		    }
		
	}
}
*/

/*
//max frequency of word
import java.util.*;
public class programming {
	
	public static void main(String[] args) {
		String s="a b d leads leads to fear leads to fear leads to fear leads to fear";
		LinkedHashMap<String,Integer> map=new LinkedHashMap<String,Integer>();
		String[] a=s.split(" ");
		for (int i = 0; i < a.length; i++) {

			int c=map.getOrDefault(a[i],0);
			map.put(a[i], c+1);
		}
		
		 Set<String> set=map.keySet();
		 String maxKey="";
		 int max=0;
		    for(String key:set) {
		    	int val=map.get(key);
		    	if(val>max) {
		    		max=val;
		    		maxKey=key;
		    	}
		    	
		    }
		System.out.println(max+":"+maxKey+" ");
	}
}
*/

/*
//disjoint
import java.util.HashSet;

public class programming {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2,4,5,4};
        int totalGroups = countDisjointGroups(arr);
        System.out.println("Total disjoint groups: " + totalGroups);
    }

    public static int countDisjointGroups(int[] arr) {
        HashSet<Integer> usedElements = new HashSet<>();
        int groups = 0;

        // Iterate through the array to form groups
        for (int num : arr) {
            // If the number is not used, we can start a new group
            if (!usedElements.contains(num)) {
                groups++; // Start a new group
                usedElements.add(num); // Add this number to the used elements
            }
        }

        return arr.length-groups;
    }
}
*/

/*
public class programming {
	int a=9;
	public static void main(String[] args) {
		int b=33;
		programming pro = new programming();
		System.out.println(b);
		System.out.println(pro.toString());//System.out.println(pro.toString(); ->  programming@24d46ca6  address or hashcode of an object
	}
}
*/

/*
public class programming {;
	public static void main(String[] args) {
		char ch='s';
		System.out.println(ch);//char type data cann't be initialize empty
	}
}
*/

/*
public class programming {;
public static void main(String[] args) {
	int [] a= {1,2,3,4,5};
	int c=0;
	for (int i = 1; i <a.length; i++) {
		if(a[i]==a[i-1]) {
			i++;
		}
		else {
			c++;
		}
		
		
	}
	if(a.length==1 || a[a.length-1]!=a[a.length-2]) {
		System.out.println(++c);
	}
}
}

public class programming {;
public static void main(String[] args) {
	int [] a= {2,2,3,3};

	for (int i = 1; i <a.length; i++) {
		while(i<a.length&&a[i]==a[i-1]  ) {
			
			i++;
		}
		System.out.println(a[i-1]);
		
	}
	if(a.length==1 || a[a.length-1]!=a[a.length-2]) {
		System.out.println(a[a.length-1]);
	}
}
}


public class programming {;
	public static void main(String[] args) {
		int [] a= {2,2,3,3};
		int freq=1;
		for (int i = 1; i <a.length; i++) {
			while(i<a.length&&a[i]==a[i-1]  ) {
				freq++;
				i++;
			}
			System.out.println(a[i-1]+" - "+freq);
			freq=1;
		}
		if(a.length==1 || a[a.length-1]!=a[a.length-2]) {
			System.out.println(a[a.length-1]+" - "+freq);
		}
	}
}
 
*/

/*
class fun{
	int x;
	fun(int x) {
		this.x=x;
	}
	void dis() {
		System.out.println("x"+x);
	}
	
}

public class programming {;
	public static void main(String[] args) {
		fun fun = new fun(3);
		fun.dis();
	}
}
	
*/




//--------------------------------String Operations-----------------------------


/*

//All programs on strings 09-11-2024 saturday from  1:45pm to 3:00pm
public class programming {
	//count vowels
	static int countVowels(String s) {
		int vowelCount=0;
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u'||
			   ch=='A' || ch=='E'|| ch=='I' || ch=='O' || ch=='U') {
				vowelCount++;
			}
		}
		return vowelCount;
	}
	//count consonants
	static int countConsonants(String s) {
		int consonantCount=0;
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z' || ch>='A' && ch<='Z' ) {
				if(!(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u'||
						   ch=='A' || ch=='E'|| ch=='I' || ch=='O' || ch=='U')) {
							consonantCount++;
						}
			}
		}
		return consonantCount;
	}
	
	//count words in a string
	static int countWords(String s) {
		int count=0;
		for (int i = 0; i < s.length()-1; i++) {
			if (s.charAt(i)==' ' && s.charAt(i+1)!=' ') {
				count++;
			}
		}
		return s.charAt(0)==' '?count:count+1;
	}
	
	//to trim leading and trailing spaces
	static String trim(String s) {
		int startIndex=0,endIndex=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=' ') {
				startIndex=i;
				break;
			}
		}
		for(int i=s.length()-1;i>=0;i--) {
			if(s.charAt(i)!=' ') {
				endIndex=i;
				break;
			}
		}
		String temp="";
		for (int i = startIndex; i <= endIndex; i++) {
			temp+=s.charAt(i);
		}
		return temp;
	}
	
	//to remove the extra spaces
	static String removeExtraSpaces(String s) {
		String temp="";
		s=trim(s);
		for(int i=0;i<=s.length()-1;i++) {
			if(s.charAt(i)!=' ' || s.charAt(i)==' ' && s.charAt(i+1)!=' ') {
				temp+=s.charAt(i);
			}
		}
		return temp;
	}
	
	//to spilt the words
	static String[] split(String s) {
		String[] array=new String[countWords(s)];
		int arrayIndex=0;
		String temp="";
		for (int i = 0; i < s.length(); i++) {
			
			if(s.charAt(i)!=' ') {
				temp+=s.charAt(i);
			}
			else if(temp.length()>0){
				array[arrayIndex++]=temp;
				temp="";
			}
		}
		if(temp.length()>0){
			array[arrayIndex]=temp;
		}
		
		return array;
	}
	
	//reverseWords
	static String reverseWord(String s) {
		String temp="";
		for (int i = s.length()-1; i >=0 ; i--) {
			temp+=s.charAt(i);
		}
		
		return temp;
	}
	
	//reverse word
	static String reverseWordAnother(String s) {
		String temp="";
		for (int i = 0; i < s.length(); i++) {
			temp=s.charAt(i)+temp;
		}
		
		return temp;
	}
	
	
	
	static String toUpperCase(String s) {
		String res="";
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z') {
				res=res+(char)(ch-32);
			}
			else {
				res+=ch;
			}
		}
		return res;
	}
	
	static String toLowerCase(String s) {
		String res="";
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if(ch>='A' && ch<='Z') {
				res=res+(char)(ch+32);
			}
			else {
				res+=ch;
			}
		}
		return res;
	}
	
	public static void main(String[] args) {
		String str="hello123";
		
		String str1="ABCDEFG";
		System.out.println(toLowerCase(str1));
		System.out.println(toUpperCase(str));
		
		
		System.out.println("Vowels are "+countVowels(str));
		System.out.println("Consonants are "+countConsonants(str));
		String s="  India      is      my              country ok!";
		System.out.println(countWords(s));
		System.out.println(trim(s));
		System.out.println(removeExtraSpaces(s));

		String[] splitedString=split(s);
		for (int i = 0; i < splitedString.length; i++) {
			System.out.print(splitedString[i]+" ");
		}
		System.out.println();
		
		//reverse the each word in a string
		for (int i = 0; i < splitedString.length; i++) {
			System.out.print(reverseWord(splitedString[i])+" ");
		}
		System.out.println();
		
		//reverse the each word in a reverse string
		for (int i = splitedString.length-1; i >=0 ; i--) {
			System.out.print(reverseWord(splitedString[i])+" ");
		}
		System.out.println();
		
		//print the word along with the length at last of the each word
		for (int i = 0; i < splitedString.length; i++) {
			System.out.print(splitedString[i]+""+splitedString[i].length()+" ");
		}
		System.out.println();
		
		//String patterns to the words in a/c the indices 1+0 ,3+2 5  
		for (int i = 1; i < splitedString.length; i++,i++) {
			System.out.print(splitedString[i]+""+splitedString[i-1]+" ");
		}
		if(splitedString.length%2!=0) {
			System.out.print(splitedString[splitedString.length-1]);
		}
		System.out.println();
		
		//to print the words in a pattern such that first+lastindex's,(first+1)+(last-1)index's..  
		for (int i = 0,j=splitedString.length-1; i<j ; i++,j--) {
			System.out.print(splitedString[i]+""+splitedString[j]+" ");
		}
		if(splitedString.length%2!=0) {
			System.out.print(splitedString[splitedString.length-1]);
		}
		System.out.println();
		
		//to print the words in a pattern such that first+lastindex's,(first+1)+(last-1)index's & each word in reverse
		for (int i = 0,j=splitedString.length-1; i<j ; i++,j--) {
			System.out.print(reverseWord(splitedString[i])+""+reverseWord(splitedString[j])+" ");
		}
		if(splitedString.length%2!=0) {
			System.out.print(splitedString[splitedString.length-1]);
		}
		System.out.println();
		
		for (int i = 0,j=splitedString.length-1; i<j ; i++,j--) {
			System.out.print(reverseWord(splitedString[i]+splitedString[j])+" ");
		}
		if(splitedString.length%2!=0) {
			System.out.print(reverseWord(splitedString[splitedString.length-1]));
		}
		System.out.println();
		
		//printing vowelcount for each word
		for (int i = 0; i < splitedString.length; i++) {
			System.out.print(splitedString[i]+countVowels(splitedString[i])+" ");
		}
		System.out.println();
		//printing consonant count for each word
		for (int i = 0; i < splitedString.length; i++) {
			System.out.print(splitedString[i]+countConsonants(splitedString[i])+" ");
		}
		
		
		
	}
}


*/



/*

import java.util.Scanner;

public class programming {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string
        System.out.println("Enter a string:");
        String s = scanner.nextLine();

        // Convert the string to a character array
        char[] ch = s.toCharArray();

        // Initialize two pointers
        int l = 0, r = ch.length - 1;

        // Reverse the string ignoring spaces
        while (l < r) {
            if (ch[l] == ' ') {
                l++;
            } else if (ch[r] == ' ') {
                r--;
            } else {
                // Swap characters
                char temp = ch[l];
                ch[l] = ch[r];
                ch[r] = temp;
                l++;
                r--;
            }
        }

        // Convert the character array back to a string
        s = new String(ch);

        // Output the result
        System.out.println("Reversed string (ignoring spaces):");
        System.out.print(s);
    }
}

*/

/*
//a string where every two digits are separated by a full stop,
import java.util.Scanner;
public class programming {
	public static void main(String[] args) { 
		Scanner scan = new Scanner(System.in);
		String s=scan.nextLine();
		int c=0;
		String temp="";
		for ( int i=s.length()-1;i>=0;i--) {
			
			if(c==2) {
				temp+=".";
				c=0;
			}
			
			temp+=s.charAt(i);
			c++;
			
		}
		System.out.println(temp);
		
		for(int i=temp.length()-1;i>=0;i--) {
			System.out.print(temp.charAt(i));
		}
		scan.close();
	}
}


*/

/*
//a string where every two and three digits are separated by a full stop alternatively
import java.util.Scanner;
public class programming {
	public static void main(String[] args) { 
		Scanner scan = new Scanner(System.in);
		String s=scan.nextLine();
		int c=0;
		String temp="";
		for ( int i=s.length()-1;i>=0;i--) {
			
			if(c==3) {
				temp+=".";
				
			}
			if(c==5) {
				temp+=".";
				c=0;
			}
			
			temp+=s.charAt(i);
			c++;
			
		}
		System.out.println(temp);
		
		for(int i=temp.length()-1;i>=0;i--) {
			System.out.print(temp.charAt(i));
		}
		scan.close();
	}
}
*/



/*
//Difference b/w dates in days
import java.util.Scanner;
public class programming {
	static int[] MONTH_DAYS_NOT_IN_LEAP_YEAR= {31,28,31,30,31,30,31,31,30,31,30,31};
	static int[] MONTH_DAYS_IN_LEAP_YEAR= {31,29,31,30,31,30,31,31,30,31,30,31};
	
	static int dif(String st_date,String end_date) {
		String[] st=st_date.split("-");
		String[] end=end_date.split("-");
		int styear=Integer.parseInt(st[0]);
		int stmonth=Integer.parseInt(st[1]);
		int stday=Integer.parseInt(st[2]);
		
		
		int endyear=Integer.parseInt(end[0]);
		int endmonth=Integer.parseInt(end[1]);
		int endday=Integer.parseInt(end[2]);
		
		int days1=countDays(styear,stmonth,stday);
		int days2=countDays(endyear,endmonth,endday);
		
		return days2-days1; 
	}

	 static int countLeapYears(int year){
		return (year/4)-(year/100)+(year/400);
	}
	
	static int countDays(int year,int month,int day) {
		int totalDays=0;
		totalDays+=day;
		
//		for (int i = 0; i < year; i++) {
//			totalDays+=isLeapYear(i)?366:365;
//		}
		
		
		int leapYears=countLeapYears(year);
		totalDays+=year*365+leapYears;
		
		
		int[] months=isLeapYear(year)?MONTH_DAYS_IN_LEAP_YEAR:MONTH_DAYS_NOT_IN_LEAP_YEAR;
		for (int i = 0; i < month-1; i++) {
			totalDays+=months[i];
		}
		
		return totalDays;
	}

	static boolean isLeapYear(int year) {
		if(year%4==0 && (year%400==0 || year%100!=0) ) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) { 
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter date in this format only yyyy-mm-dd");
		String st_date=scan.nextLine();
		String end_date=scan.nextLine();
		scan.close();
		System.out.println(dif(st_date,end_date));
	
	}
}

*/

/*

//Estimating future date
import java.util.Scanner;
class programming{
	
	static int[] MONTH_DAYS_NOT_IN_LEAP_YEAR= {31,28,31,30,31,30,31,31,30,31,30,31};
	static int[] MONTH_DAYS_IN_LEAP_YEAR= {31,29,31,30,31,30,31,31,30,31,30,31};
	
	static String findingFutureDate(String st_date,int adding_days) {
		String[] start_date=st_date.split("-");
		
		int year=Integer.parseInt(start_date[0]);
		int month=Integer.parseInt(start_date[1]);
		int day=Integer.parseInt(start_date[2]);
		
		while(adding_days>0) {
			int[] months=isLeapYear(year)?MONTH_DAYS_IN_LEAP_YEAR:MONTH_DAYS_NOT_IN_LEAP_YEAR;
			int daysInCurrentMonth=months[month-1];
			if(day+adding_days<=daysInCurrentMonth) {
				day+=adding_days;
				adding_days=0;
			}
			else {
				
				adding_days=adding_days-(daysInCurrentMonth-day+1);
				day=1;
				month++;
				if(month>12) {
					month=1;
					year++;
				}
			}
		}
		
		return String.format("%04d-%02d-%02d",year,month,day);
	}
	
	static boolean isLeapYear(int year) {
		if(year%4==0 && (year%400==0 || year%100!=0) ) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter date in this format only yyyy-mm-dd");
		String st_date=scan.nextLine();
		int adding_days=scan.nextInt();
		scan.close();
		System.out.println(findingFutureDate(st_date,adding_days));
		
		
	}
}


*/



/*

//expiry date
class ProductExpiry {

    // Method to check if the product is expired
    public static boolean isExpired(String manufacturingDate, int expiryMonths) {
        // Fixed current date: 01-06-2024 (year, month, day)
        int currentYear = 2024;
        int currentMonth = 6;
        int currentDay = 1;

        // Parse the manufacturing date
        String[] parts = manufacturingDate.split("-");
        int manufactureYear = Integer.parseInt(parts[0]);
        int manufactureMonth = Integer.parseInt(parts[1]);
        int manufactureDay = Integer.parseInt(parts[2]);

        // Add the expiry months to the manufacturing date
        int expiryMonth = manufactureMonth + expiryMonths;
        int expiryYear = manufactureYear;

        // Adjust year and month if the expiryMonth exceeds 12
        while (expiryMonth > 12) {
            expiryMonth -= 12;
            expiryYear++;
        }

        // Check if the product is expired
        if (expiryYear < currentYear) {
            return true; // Expiry date is before current date
        } else if (expiryYear > currentYear) {
            return false; // Expiry date is after current date
        } else {
            // If the expiry year is the same, compare months
            if (expiryMonth < currentMonth) {
                return true; // Expiry month is before current month
            } else if (expiryMonth > currentMonth) {
                return false; // Expiry month is after current month
            } else {
                // If the expiry month is the same, compare the day
                return manufactureDay <= currentDay;
            }
        }
    }

    public static void main(String[] args) {
        // Example 1: Manufacturing date "2022-01-15" with an expiry duration of 12 months
        String manufacturingDate1 = "2022-01-15";
        int expiryMonths1 = 12;
        System.out.println(isExpired(manufacturingDate1, expiryMonths1)); // Output: true

        // Example 2: Manufacturing date "2023-06-20" with an expiry duration of 18 months
        String manufacturingDate2 = "2023-06-20";
        int expiryMonths2 = 18;
        System.out.println(isExpired(manufacturingDate2, expiryMonths2)); // Output: false
    }
}

*/

/*
//even subStrings


class programming{
	
	static void printEvenLength(String s) {
		
		for(int i=1;i<=s.length();i++) {
			
			for(int j=0;j<=s.length()-i;j++) {
				String temp="";
				for(int k=j;k<i+j;k++) {
					temp+=s.charAt(k);
				}
				if(temp.length()%2==0) {
					System.out.println(temp);	
				}	
				
			}
		}
	}
	public static void main(String[] args)  {
		String s="abcd";
		printEvenLength(s);
	}
}
*/

/*

//
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class programming {

    public static int find_date_difference(String start_date, String end_date) {
        // Parse the date strings into LocalDate objects
        LocalDate startDate = LocalDate.parse(start_date);
        LocalDate endDate = LocalDate.parse(end_date);
        
        // Calculate the difference in days
        return (int) ChronoUnit.DAYS.between(startDate, endDate);
    }

    public static void main(String[] args) {
        // Sample Input
        String start_date = "2024-05-10";
        String end_date = "2024-05-15";
        
        // Output the difference in days
        System.out.println(find_date_difference(start_date, end_date));
    }
}

*/

/*

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class programming {

    // Method to check if the product is expired
    public static boolean isExpired(String manufacturingDate, int expiryMonths) {
        // Define the fixed current date for comparison (01-06-2024)
        LocalDate currentDate = LocalDate.of(2024, 6, 1);

        // Parse the manufacturing date using DateTimeFormatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate manufactureDate = LocalDate.parse(manufacturingDate, formatter);

        // Add the expiry months to the manufacturing date
        LocalDate expiryDate = manufactureDate.plusMonths(expiryMonths);

        // Compare the expiry date with the current date
        return expiryDate.isBefore(currentDate) || expiryDate.isEqual(currentDate);
    }

    public static void main(String[] args) {
        // Example 1: Manufacturing date "2022-01-15" with an expiry duration of 12 months
        String manufacturingDate1 = "2022-01-15";
        int expiryMonths1 = 12;
        System.out.println(isExpired(manufacturingDate1, expiryMonths1)); // Output: true

        // Example 2: Manufacturing date "2023-06-20" with an expiry duration of 18 months
        String manufacturingDate2 = "2023-06-20";
        int expiryMonths2 = 18;
        System.out.println(isExpired(manufacturingDate2, expiryMonths2)); // Output: false
    }
}
*/

/*
import java.util.*;

class programming {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 1, 2, 3, 2, 4, 5, 6, 8 };
		LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

		for (int i = 0; i < a.length; i++) {
			map.put(a[i], map.getOrDefault(a[i], 0) + 1);
		}
		Collection<Integer> keys=map.keySet();
		int count=keys.size();
		int c=0;
		System.out.println(count);
		System.out.print("{");
		for (Integer key : keys) {
			int value=map.get(key);
			System.out.print(key+":"+value);
			c++;
			if(c==keys.size()) {
				break;
			}
			System.out.print(", ");
		}
		System.out.println("}");
		System.out.println(map);
	}
}
*/

/*

import java.util.*;

class programming {
	
	 void reverse(int[] a) {
		int st=0;
		int end=a.length-1;
		while(st<=end) {
			int temp=a[st];
			a[st]=a[end];
			a[end]=temp;
			st++;
			end--;
		}
		
	}
	public static void main(String[] args) {
		
		programming program = new programming();
		int[] a = { 1, 2, 3, 1, 2, 3, 2, 4, 5, 6, 8 };
		for (int i=0; i <a.length; i++) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
		Arrays.sort(a);
		for (int i=0; i <= a.length-1; i++) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
		program.reverse(a);
		for (int i=0; i <a.length; i++) {
			System.out.print(a[i]+" ");
		}
	}
}

*/

/*

class programming{
	public static void main(String[] args) {
		String s="12345671235678123";
		String s1="123";int c=0;
		char ch='\u0000';
		int index=0;
		System.out.println(s.codePointAt(0));
		System.out.println(ch);
		while((index=s.indexOf(s1,index))!=-1) {
			c++;
			index+=s1.length();
		}
		System.out.println(c);
	}
}

*/

/*
class Parent{
	static void disp() {
		System.out.println("Hello");
	}
}

class Child extends Parent{

}
class programming{
	static short a =0;
	public static void main(String[] args) {
		a=32767;
		a=(short)(a+1);
		System.out.println(++a);
		
		
	}
}
*/

/*
class programming {
	public static void main(String[] args) {
		int n = 3;

		int mul = 0;
		int mulSum = 0;
		int[] a = { 1,5,3,2 };
		for (int i = n; i <= a.length; i++) {
			for (int j = 0; j <= a.length - i; j++) {
				int min = Integer.MAX_VALUE;
				int max = Integer.MIN_VALUE;
				for (int k = j; k < j + i; k++) {
					System.out.print(a[k] + " ");
					if (a[k] < min) {
						min = a[k];
					}
					if (a[k] > max) {
						max = a[k];
					}
				}
				System.out.println();
				mul = min * max;
				mulSum += mul;

			}
		}
		System.out.println("mulSum ="+mulSum);
	}
}
*/

//Employability

/*

class programming {
	
	
	static void reapFacOfK(int[] a,int k) {
		int reap=0;
		int c=0;
		for(int i=0;i<a.length-1;i++) {
			if(a[i]==a[i+1]) {
				c++;
				reap=a[i];
			}
			else if(c>0){
				if(factotsOfK(reap,k)) {
					System.out.println(reap);
				}
				c=0;
				reap=0;
			}
		}
		if(c>0){
			if(factotsOfK(reap,k)) {
				System.out.println(reap);
			}
			c=0;
			reap=0;
		}
	}
	
	static boolean factotsOfK(int num,int k) {
		if(k%num==0) {
			return true;
		}
		return false;
	}
	
	
	
	public static void main(String[] args) {
		int[] a= {1,2,2,3,3,4,5,5,5,6};
		int k=12;
		reapFacOfK(a,k);
	}
}



*/

/*

class programming {
	static String longestSubString(String s) {
		String res="";
		String curString=""+s.charAt(0);
		for(int i=1;i<s.length();i++) {
			if(s.charAt(i)-s.charAt(i-1)==1) {
				curString+=s.charAt(i);
			}
			else {
				if(curString.length()>res.length()) {
					res=curString;
				}
				curString=""+s.charAt(i);
			}
			
		}
		if(curString.length()>res.length()) {
			res=curString;
		}
		return res;
	}
	public static void main(String[] args) {
		String s="howabcdefarefghyiou";
		System.out.println(longestSubString(s));
	}
}


*/

/*

class programming {
	
	static String longestSubString(String s) {
		String res="";
		String curString="";
		for(int i=0;i<s.length();i++) {
//			char ch=s.charAt(i);
			if(i==0 || s.charAt(i) == s.charAt(i - 1) + 1) {
				System.out.println(s.charAt(i));
				curString+=s.charAt(i);
			}
			else {
				if(curString.length()>res.length()) {
					res=curString;
				}
				curString=""+s.charAt(i);
			}
			
		}
		if(curString.length()>res.length()) {
			res=curString;
		}
		return res;
	}
	public static void main(String[] args) {
		String s="howabcdefarefghyiou";
		System.out.println(longestSubString(s));
	}
}

*/

/*

class CompareTotalSalary implements Comparator<Customer>{
	@Override
	public int compare(Customer c1, Customer c2) {
		Integer salary1=c1.getSalary();
		Integer salary2=c2.getSalary();
		return salary1.compareTo(salary2);
	}
}

class Customer{
	private int id;
	private String name;
	private String item;
	private int salary;
	public Customer() {
	
	}
	Customer(int id,String name,String item,int salary){
		this.id=id;
		this.name=name;
		this.item=item;
		this.salary=salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getItem() {
		return item;
	}
	public void setItem(String item) {
		this.item = item;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
		public String toString() {
			// TODO Auto-generated method stub
			return id+"-"+name+"-"+item+"-"+salary;
		}
	
}

class programming{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Customer c = new Customer();
		System.out.println("Enter no of employee details to take");
		int n=scan.nextInt();
		scan.nextLine();
		Customer[] cust=new Customer[n];
		for (int i = 0; i < n;i++) {
			c = new Customer();
			System.out.println("Enter details of customer"+(i+1));
			String details=scan.nextLine();
			String[] a=details.split(",");
			c.setId(Integer.parseInt(a[0]));
			c.setName(a[1]);
			c.setItem(a[2]);
			c.setSalary(Integer.parseInt(a[3]));
			cust[i]=c;	
		}
		
		TreeSet<Customer> ts = new TreeSet<>(new CompareTotalSalary());
		for (int i = 0; i < n; i++) {
			ts.add(cust[i]);
		}
		
		System.out.println(ts);
	}
}

*/

//1,alex,phone,200000
//2,bob,phone,2000
//3,vishn,movieticket,280

/*

class CompareTotalSalary implements Comparator<Customer>{
	@Override
	public int compare(Customer c1, Customer c2) {
		Integer salary1=c1.getSalary();
		Integer salary2=c2.getSalary();
		return salary1.compareTo(salary2);
	}
}

class Customer{
	private int id;
	private String name;
	private String item;
	private int salary;
	public Customer() {
	
	}
	Customer(int id,String name,String item,int salary){
		this.id=id;
		this.name=name;
		this.item=item;
		this.salary=salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getItem() {
		return item;
	}
	public void setItem(String item) {
		this.item = item;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
		public String toString() {
			// TODO Auto-generated method stub
			return id+"-"+name+"-"+item+"-"+salary;
		}
	
}

class programming{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Customer c = new Customer();
		System.out.println("Enter no of employee details to take");
		int n=scan.nextInt();
		scan.nextLine();
		Customer[] cust=new Customer[n];
		for (int i = 0; i < n;i++) {
			c = new Customer();
			System.out.println("Enter details of customer"+(i+1));
			String details=scan.nextLine();
			String[] a=details.split(",");
			c.setId(Integer.parseInt(a[0]));
			c.setName(a[1]);
			c.setItem(a[2]);
			c.setSalary(Integer.parseInt(a[3]));
			cust[i]=c;	
		}
		
		ArrayList<Customer> ts = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			ts.add(cust[i]);
		}
		Collections.sort(ts,new CompareTotalSalary());
		System.out.println(ts);
	}
}


*/

/*
import java.util.ArrayList;
import java.util.Scanner;

class Customer{
	private int id;
	private String name;
	private String item;
	private int salary;
	public Customer() {
	
	}
	Customer(int id,String name,String item,int salary){
		this.id=id;
		this.name=name;
		this.item=item;
		this.salary=salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getItem() {
		return item;
	}
	public void setItem(String item) {
		this.item = item;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
		public String toString() {
			// TODO Auto-generated method stub
			return id+"-"+name+"-"+item+"-"+salary;
		}
	
}

class programming{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Customer c = new Customer();
		System.out.println("Enter no of employee details to take");
		int n=scan.nextInt();
		scan.nextLine();
		Customer[] cust=new Customer[n];
		for (int i = 0; i < n;i++) {
			c = new Customer();
			System.out.println("Enter details of customer"+(i+1));
			String details=scan.nextLine();
			String[] a=details.split(",");
			c.setId(Integer.parseInt(a[0]));
			c.setName(a[1]);
			c.setItem(a[2]);
			c.setSalary(Integer.parseInt(a[3]));
			cust[i]=c;	
		}
		ArrayList al = new ArrayList();
	
	}
}

*/


/*


class programming {

	static boolean isPrime(int num) {
		if (num <= 1) {
			return false;
		} else if (num == 2 || num == 3) {
			return true;
		} else if (num % 2 == 0 || num % 3 == 0) {
			return false;
		} else {
			for (int i = 5; i * i <= num; i = i + 6) {
				if (num % i == 0 || num % (i + 2) == 0) {
					return false;
				}
			}
		}

		return true;
	}

	public static void main(String[] args) {
		int[] a = { 2, 3, 5, 7, 8, 11, 13, 17 };

		int st = 0;
		int temp_st = 0;
		int end = 0;
		int c = 0;
		int max_c = 0;
		for (int size = 1; size <= a.length; size++) {
			for (int i = 0; i <= a.length - size; i++) {
				for (int j = i; j < size + i; j++) {

					if (isPrime(a[j])) {

						c++;
						if (c > max_c) {
							System.out.println("c" + c);
							max_c = c;
							end = j;
							st = temp_st;
							System.out.println(st + " " + end);
						}
					} else {
						temp_st = i + 1;
						c = 0;
					}
				}
//				System.out.println();
			}
//			System.out.println();
		}

		for (int i = st; i <= end; i++) {
			System.out.print(a[i] + " ");
		}
	}
}


*/

/*

class programming {
	static int count1=0;
	static int count2=0;
	public static void main(String[] args) {
		int loopCount1=0;
		int loopCount2=0;
		count1++;
		if(count1%2==0 && loopCount1<5) {
			System.out.println(count1);
			loopCount1++;
			main(args);			
		}
		
		if(count1<10) {			
			main(args);
		}

		
		
	}
}

*/




/*


import java.util.*;



public class programming { 

   public static void main(String[] args) {
	  
	   Scanner scan = new Scanner(System.in);
	  int[] a = {3,-2,0,4};
	   int[] vehicleSlam = vehicleSlam(a);
	   for (int i = 0; i < vehicleSlam.length; i++) {
		System.out.println(vehicleSlam[i]+" ");
	}
	}
   public static int[] vehicleSlam(int[] vehicles) {
       Stack<Integer> stack = new Stack<>();

       for (int vehicle : vehicles) {
           boolean vehicleSurvives = true;

           while (!stack.isEmpty() && stack.peek() > 0 && vehicle < 0) {
               int top = stack.peek();
               int absTop = Math.abs(top);
               int absVehicle = Math.abs(vehicle);

               if (absTop == absVehicle) {
                   stack.pop();
                   vehicleSurvives = false;
                   break;
               } else if (absTop > absVehicle) {
                   vehicleSurvives = false;
                   break;
               } else {
                   stack.pop();
               }
           }

           if (vehicleSurvives) {
               stack.push(vehicle);
           }
       }

       int[] result = new int[stack.size()];
       for (int i = stack.size() - 1; i >= 0; i--) {
           result[i] = stack.pop();
       }
       return result;
   }
}

*/



/*
import java.util.*;

class programming {

    public static void main(String[] args) {
        System.out.println(getEncodedName("xyyx")); // Expected output: "xyyx"
    }

    public static String getEncodedName(String letters) {
        int[] freq = new int[26];  // Frequency of each letter

        // Count character frequencies
        for (char c : letters.toCharArray()) {
            freq[c - 'a']++;
        }

        StringBuilder firstHalf = new StringBuilder();  // First half of the palindrome
        StringBuilder secondHalf = new StringBuilder();  // Second half of the palindrome
        char middleChar = 0;  // Middle character for odd frequencies
        boolean hasMiddle = false;

        // Build the palindrome
        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 == 1) {
                // If a character appears an odd number of times, it must go in the middle
                if (hasMiddle) {
                    // More than one character with an odd frequency means palindrome is impossible
                    return "";
                }
                hasMiddle = true;
                middleChar = (char) (i + 'a');
            }

            // Append half of the even occurrences
            firstHalf.append(String.valueOf((char) (i + 'a')).repeat(freq[i] / 2));
        }

        // Second half is the reverse of the first half
        secondHalf.append(firstHalf).reverse();

        // If there's a middle character, place it between the two halves
        return firstHalf.toString() + (hasMiddle ? middleChar : "") + secondHalf.toString();
    }
}


*/


/*


import java.io.*;
import java.util.*;

class programming {

    public static void main(String[] args) {
        // Test case: initialize your list
        List<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(5);
        list.add(6);

        // Find and print the optimum minimum sum
        System.out.println(findOptimumMinSum(list));
    }

    public static int findOptimumMinSum(List<Integer> centers) {
        // Handle edge cases for list with fewer than 2 centers
        if (centers.size() < 2) {
            return 0;
        }
        
        // Sort the list to easily pick centers close to each other
        Collections.sort(centers);
        
        int n = centers.size();
        int minSum = Integer.MAX_VALUE; // Initialize with a very large value
        
        // We now check the sum of minimum distances for all consecutive pairs
        // We don't need to check all pairs because the smallest sum will come
        // from nearby or consecutive warehouse positions in sorted order.
        
        // Try splitting the sorted list at every point and calculate the distance
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int warehouse1 = centers.get(i);
                int warehouse2 = centers.get(j);
                
                // Calculate the sum of minimum distances for the current pair of warehouses
                int currentSum = 0;
                for (int center : centers) {
                    currentSum += Math.min(Math.abs(center - warehouse1), Math.abs(center - warehouse2));
                }
                
                // Track the minimum sum encountered
                minSum = Math.min(minSum, currentSum);
            }
        }

        return minSum;
    }
}


*/


