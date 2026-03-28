
/*

public class Interviewprac
{
    public static void main(String[] args) 
    {
        int n = 4;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) 
            {
                if (i == 0 || j == 0 || i == n - 1 || j == n - 1)
                {
                    if ((i == 0 && j == 0) || (i == n - 1 && j == n - 1) || (i == n - 1 && j == 0) || (i == 0 && j == n - 1)) 
                    {
                        System.out.print("-" + " ");
                    } else {
                        System.out.print("*" + " ");
                    }
                }
                else
                {
                    System.out.print("-" + " ");
                }
            }
            System.out.println();
        }
    }
}
*/

/*
//OUTput
//*+*+*+*+*+
import java.util.Scanner;
public class Interviewprac
{    public static void main(String[] args) 
    {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for (int i=1;i<=n;i++)
        {
            if (i%2!=0)
            {
                System.out.print("*");
            }
            else
            {
                System.out.print("+");
            }
        }
    }
}
*/
/*
//ploceus software private limited
//"jjaavvaa"  it print every  character twice
public class Interviewprac
{    public static void main(String[] args) 
    {
        String s="java";
        String c="";
        for (int i=0;i<=3;i++){
            for (int j=0;j<=1;j++)
            {
                c=c+s.charAt(i);
                
            }
            
        } System.out.print(c);
    }
}
*/

/*
//remove vowels in a string & to print consonants of a string
//ITOrizon Inc
public class Interviewprac {
    public static void main(String[] args) {
		String s="programming";
		String con="";
		for (int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if (ch >= 'a' && ch <= 'z' && (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'))
			{

			}
			else{
				con=con+ch;
			}
		}
		System.out.println(con);
	}
}
*/

/*
//TO PRINT upto N no.of prime numbers
//ITOrizon Inc
import java.util.Scanner;
public class Interviewprac { 
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    for (int i=1;i<=n;i++) 
    {
         int c=0; 
         for (int j=1;j<=i;j++)
         {
             if (i%j==0)  
             {
                c=c+1;
             }
         }
         
     if(c==2)
    {
    System.out.print(i+" ");
    }
      }
    }
    }
*/

/*
//TO PRINT prime numbers in b/w two given numbers
//signiwis company
import java.util.Scanner;
class Interviewprac {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();
        for (int i = m; i <= n; i++) 
        {
            int c = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    c++;
                }
            }
            if (c == 2) {
                System.out.print(i + " ");
            }
        }
    }
}
*/

/*
import java.util.Scanner;
class Interviewprac {
    public static boolean checkPrime(int m)
    {
        for (int i=2;i*i<=m;i++)
        {
            if (m%i==0)
            {
                return false;
            }
        }
        return true;
    }
    public static void printPrimes(int m,int n)
    {
        for (int i=m;i<=n;i++)
        {
            if (checkPrime(i))
            {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();
        scanner.close();
        // boolean res=checkPrime(m);
        // System.out.print(res);
        printPrimes(m,n);
    }
}

*/

/*
//UBQ company
//Bubble sort
//n=5
// User program finished
// 5 4 3 1 2 
// Sorted array 
// 1 2 3 4 5 
import java.util.Scanner;
class Interviewprac {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //array cration
        int n=scan.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter elements of an array ");
        for (int i=0;i<arr.length;i++)
        {
            
            arr[i]=scan.nextInt();
        }
        for (int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
            
        }
        //bubble sort logic
        int temp;
        for (int i=0;i<arr.length-1;i++)
        {
            for (int j=0;j<arr.length-i-1;j++)
            {
                if (arr[j]>arr[j+1])
                {
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }
            }
        }
        System.out.println();
        System.out.println("Sorted array ");
         System.out.print(arr[n-1]);
      
    }
}
*/

/*
//ploceus software company
//character grid pattern
class Interviewprac {
    public static void main(String[] args) {
       
        String s="abcdefg";
        int n=4;
        for (int i=0;i<s.length();i++)
        {
            System.out.print(s.charAt(i));
            if ( (i+1)%n==0)  
            {
                System.out.println();
            }
        }
    }
}
*/

/*

//ARMSTRONG CHECK
import java.util.Scanner;
class Interviewprac {
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
// Your code here
int n=scanner.nextInt();
if (n>0){
int temp=n;
int temp1=n;
int sum=0;
int c=0;
while (temp>0)
{
temp=temp/10;
c++;
}
while(temp1>0)
{
int digit=temp1%10;
sum=sum+(int)Math.pow(digit,c);
temp1=temp1/10;
}
if (n==sum)
{
System.out.print("Armstrong");
}
else
{
    System.out.print("Not Armstrong");

}
}
}
}*/

/*
//ANAGRAM
import java.util.Arrays;
class Interviewprac {

  public static void main(String[] args) {
        String s1="Funeral";
         String s2="Real fun";
        String temp="";
        for (int i=0;i<s1.length();i++)
        {
           if (s1.charAt(i)!=' ')
           {
             temp=temp+s1.charAt(i);
           }
        }
        s1=temp;
        temp="";
        for (int i=0;i<s2.length();i++)
        {
           if (s2.charAt(i)!=' ')
           {
             temp=temp+s2.charAt(i);
           }
        }
        s2=temp;
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        char[] arr1=s1.toCharArray();
        char[] arr2=s2.toCharArray();
         Arrays.sort(arr1);
         Arrays.sort(arr2);
         
         s1=new String(arr1);
         s2=new String(arr2); 
         System.out.println(s1);
        System.out.println(s2);

        boolean res= (s1.equals(s2));
        System.out.println(res);

    }
    
}
*/

/*
//To check prefix and reverse suffix are  same and print 
// supai infotech india private limited
//s=abxyzba
//o/p=ab
import java.util.Scanner;
class Interviewprac {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        String s=sc.next();
        int c=0;
        String test="";
        int f=0;
        int L=s.length()-1;
        boolean isPallindrome=true;
        while(f<=L)
        {
            if (s.charAt(f)!=s.charAt(L))
            {
                isPallindrome=false;
                break;
            }
            else{
                test=test+s.charAt(f);
                c++;
            }
            f++;
            L--;
        }
        if (c>0)
        {
            if(isPallindrome)
            {
                System.out.print(test);
                int st=s.length()%2==0?test.length()-1:test.length()-2;
                for (int i=st;i>=0;i--)
                {
                    System.out.print(test.charAt(i));
                }
            }
            else
            {
                System.out.print(test);
            }
        }
        else{
            System.out.println("None");
        }
        

    }
}
   
*/

/*
public class Interviewprac {

    public static void main(String[] args) {
        int number = 52; // The number for which we want the multiplication table

        System.out.println("Multiplication Table for " + number + ":");
        
        for (int i = 0; i <= 10; i++) {
            int result = number * i;
            // Format the numbers to always show at least 2 digits
            System.out.format("%02d x %02d = %02d%n", number, i, result);
            //System.out.printf("%02d ", a[i][j]); formats each integer to
            //be at least 2 digits wide, with leading zeros if necessary (%02d), 
            //and adds a space after each number to ensure separation.
        }
    }
}
*/

/*
public class Interviewprac {

    public static void main(String[] args) {
        double number = 3.141592653589793; // Example floating-point number

        // Print the number with exactly 4 decimal places
        System.out.format("Number with 4 decimal places: %.4f", number);
        System.out.println();
        // Alternatively, using printf
        System.out.printf("Number with 4 decimal places: %.4f%n", number);
    }
}

*/

/*

//reverse words in string
import java.util.Scanner;

public class Testprograms {
    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
        String s = "hello world fghjk";
        int st = 0;
        int end = 0;
        int tempend = 0;
        String rev = "";

        // Loop through the string
        for (int i = 0; i < s.length(); i++) {

            // Check if the current character is a space or the last character in the string
            if (s.charAt(i) == ' ' || i == s.length() - 1) {
                end = (i == s.length() - 1) ? i : i - 1; // Adjust for the last word
              
                // Reverse the word from st to end
                for (int j = end; j >= st; j--) {
                    rev += s.charAt(j);
                }

                // Print the reversed word followed by a space if it's not the last word
                if (i != s.length() - 1) {
                    rev += " ";
                }

                // Set the start of the next word
                st = i + 1;
            }
        }

        // Print the full reversed string
        System.out.print(rev);
    }
}
*/



/*
//Equilibrium element

import java.util.Scanner;

public class Interviewprac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int[] a = {3, 1, 2, 2, 1};

        // Find the equilibrium element
        int leftSum = 0;
        int totalSum = 0;
        boolean found = false;

        // Calculate total sum of the array
        for (int i = 0; i < a.length; i++) {
            totalSum += a[i];
        }

        // Iterate to find the equilibrium
        for (int i = 0; i < a.length; i++) {
            totalSum -= a[i];

            if (leftSum == totalSum) {
                System.out.println("Equilibrium element is: " + a[i] + " at index " + i);
                found = true;
            }

            leftSum += a[i];
        }

        if (!found) {
            System.out.println("No equilibrium element found.");
        }

        sc.close();
    }
}

*/


/*
public class CaseSwapper {
    
    public static void main(String[] args) {
        String input = "Hello World! Java Programming.";
        String swapped = swapCases(input);
        System.out.println("Original: " + input);
        System.out.println("Swapped Cases: " + swapped);
    }

    // Method to swap cases of characters in a string without built-in methods
    public static String swapCases(String str) {
        // Use a StringBuilder to efficiently build the result
        StringBuilder result = new StringBuilder();
        
        // Iterate through each character in the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            // Check if the character is uppercase (A-Z)
            if (ch >= 'A' && ch <= 'Z') {
                // Convert to lowercase (a-z)
                char swapped = (char) (ch + ('a' - 'A'));
                result.append(swapped);
            } 
            // Check if the character is lowercase (a-z)
            else if (ch >= 'a' && ch <= 'z') {
                // Convert to uppercase (A-Z)
                char swapped = (char) (ch - ('a' - 'A'));
                result.append(swapped);
            } 
            // Non-alphabetical characters remain unchanged
            else {
                result.append(ch);
            }
        }
        
        return result.toString();
    }
}
//---------------------------------------------------------------------------------------------------
public class CaseSwapper {

    public static void main(String[] args) {
        String input = "Hello World! Java Programming.";
        String swapped = swapCases(input);
        System.out.println("Original: " + input);
        System.out.println("Swapped Cases: " + swapped);
    }

    // Method to swap cases of characters in a string without built-in methods
    public static String swapCases(String str) {
        StringBuilder result = new StringBuilder();
        
        // Iterate through each character in the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            // Check if the character is uppercase (A-Z)
            if (ch >= 'A' && ch <= 'Z') {
                // Convert to lowercase (a-z) by adjusting ASCII values
                // ASCII of 'a' is 97 and 'A' is 65, so difference is 32
                char swapped = (char) (ch + 32); 
                result.append(swapped);
            } 
            // Check if the character is lowercase (a-z)
            else if (ch >= 'a' && ch <= 'z') {
                // Convert to uppercase (A-Z) by adjusting ASCII values
                // ASCII of 'a' is 97 and 'A' is 65, so difference is 32
                char swapped = (char) (ch - 32); 
                result.append(swapped);
            } 
            // Non-alphabetical characters remain unchanged
            else {
                result.append(ch);
            }
        }
        
        return result.toString();
    }
}

*/

/*
//sumOfDigitsUntilSingleDigit
public class Interviewprac {
	static int sumOfDigitsUntilSingleDigit(int n)
	{
		while(n>9)
		{
			n=sumOfDigits(n);
		}
		return n;
	}
	static int sumOfDigits(int n)
	{
		int sum=0; 
		while(n!=0)
		{
			sum=sum+n%10;
			n/=10;
		}
		return sum;
	}
    public static void main(String[] args) {
    	int  num=721;
    	int res=sumOfDigitsUntilSingleDigit(num);
    	System.out.println(res);
    }
}	

*/

/*
//sumOfDigitsUntilSingleDigit
public class Interviewprac {
	 public static void main(String[] args) {
	 int  num=9;
	 if(num==0)
	 {
		 System.out.println(0);
	 }
	 else
	 {
		 System.out.println(1+(num-1)%9);// why not this means (num)%9 if numis multiple of 9 it gives zero. so (1+(num-1)%9)
	 }
	}
}
*/

/*
//sumOfDigitsUntilSingleDigit
public class Interviewprac {

    // Method to compute single digit by summing digits repeatedly
   
    // Method to compute single digit using digital root formula
    public static int getDigitalRoot(int number) {
        if (number == 0) return 0; // Handle zero separately
        return 1 + (number - 1) % 9;
    }

    public static void main(String[] args) {
        int number = 9875;
        
       
        // Using digital root formula
        int digitalRoot = getDigitalRoot(number);
        System.out.println("Digital root: " + digitalRoot);
    }
}

*/


/*
//isBalancedParenthesis
import java.util.*;

public class Interviewprac {

	static boolean isBalancedParenthesis(String s) {
		Stack<Character> myStack = new Stack<Character>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == '(' || ch == '{' || ch == '[') {
				myStack.push(ch);
			} else if (!myStack.isEmpty() && ch == ')' && myStack.peek() == '(' || ch == ']' && myStack.peek() == '['
					|| ch == '}' && myStack.peek() == '{') {
				myStack.pop();
			} else {
				return false;
			}
		}
		if (myStack.isEmpty()) {
			return true;
		} else {
			return false;
		}
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.next();

		System.out.println(isBalancedParenthesis(s));

	}

}
*/

/*

//rotate array
import java.util.Scanner;

public class Interviewprac {
	 public static void main(String[] args) {
		 Scanner scan =new Scanner(System.in);
		 int[] a= {0,1,2,3,4};
		 int n=a.length;
		 int k=scan.nextInt();
		 k=k%n;
		 int[] b=new int[a.length];
		 for (int i = 0; i < a.length; i++) {
			b[(i-k+n)%n]=a[i];
		}
		 for (int i = 0; i < b.length; i++) {
			System.out.print(b[i]+" ");
		}
		 
	 }
}


*/

/*
//conversion from 24 to 12 hour time format
import java.util.Scanner; 
public class Interviewprac {
	 public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		int hour=scan.nextInt();
		int min=scan.nextInt();
		String period="AM";
		if(hour >23) {
			System.out.printf("Please enter valid time ranges");   
			
        }
		else if (hour == 0) {
            hour = 12; // Midnight case
        } 
		else if (hour == 24) {
            hour = 0; // Midnight case
        }
		else if(hour<=11) {
			System.out.printf("%02d:%02d%s%n", hour, min, period);		}
		else if (hour >= 12 && hour<=23) 
		{
            period = "PM";
            if (hour > 12) {
                hour -= 12; // Convert PM hour to 12-hour format
            } 
            System.out.printf("%02d:%02d %s%n", hour, min, period);            
            
        }
		
		
		
		
		
	 }
	 
}


*/


