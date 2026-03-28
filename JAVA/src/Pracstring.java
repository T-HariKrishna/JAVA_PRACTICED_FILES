
/*import java.util.Scanner;

//Array 
class Car
{
String name;
double cost;
}
public  class  Pracstring
{
	public static void main(String[] args)
	
	{
		Scanner scan =new Scanner(System.in);
        System.out.println("Enter no.of company's");
		int n=scan.nextInt();
		Car[] c =new Car[n];
		int i;
		for (i=0;i<c.length;i++)
		{
			System.out.println("Enter car details:"+i);
			c[i]  =new Car();
			c[i].name =scan.next();
			c[i].cost =scan.nextDouble();
			
			
		}
		for (i=0;i<c.length;i++)
		{
			System.out.println("Name "+c[i].name +" ");
			System.out.println("Cost "+c[i].cost +" ");
		 System.out.println("----");
        }
       
	}

}
*/

/*

//String reverse
import java.util.Scanner;
public  class  Pracstring
{
	static String reverse(String s)
	{
		String t="";
		for (int i=s.length()-1;i>=0;i--)
		{
			t=t+s.charAt(i);
		}
	return t;
	}
public static void main(String[] args)
	{
		
		Scanner scan =new Scanner(System.in);
		String s=scan.next();
		System.out.println(reverse(s));

	}
}
*/


/*
//Revere a string using main method
import java.util.Scanner;
public  class  Pracstring
{
	public static void main(String[] args)
	{
		Scanner scan =new Scanner(System.in);
		String s=scan.next();
		String rev="";
		for (int i=s.length()-1;i>=0;i--)
		{
			
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
	}
}
*/

/*
//IS pallindrome
import java.util.Scanner;
public  class  Pracstring
{
	public static void main(String[] args)
	{
		Scanner scan =new Scanner(System.in);
		String s=scan.next();
		String rev="";
		for (int i=s.length()-1;i>=0;i--)
		{
			
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
		if (s.equals(rev))
		{
			System.out.println("is pallindrome");
		}
		else{
			System.out.println("is not pallindrome");
		}
	}
}
*/

/*
//Is PAllindrome
import java.util.Scanner;
public class Pracstring {
    static boolean isPallindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.next();
        System.out.println(isPallindrome(s)); // Corrected method call
        scan.close(); // It is a good practice to close the scanner
    }
}
*/

/*
//count vowels in a string
import java.util.Scanner;
public class Pracstring {

	static int countVowels(String s)
	{
		int count=0;
		for (int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
			{
				count+=1;
			}
		}
	return count;
	}
	 public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.next();
        System.out.println(countVowels(s)); 
        scan.close(); 
	}
}
*/

/*
//remove vowels in a string & to print consonants of a string
//ITOrizon Inc
import java.util.Scanner;
public class Pracstring {

	static String removeVowels(String s)
	{
		String con="";
		for (int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
			{
				
			}
			else{
				con=con+c;
			}
		}
	return con;
	}
	 public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.next();
        System.out.println(removeVowels(s)); 
        scan.close(); 
	}
}
*/



/*
//to print the count of consonants only
import java.util.Scanner;
public class Pracstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        int count = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
// The condition (c >= 'a' && c <= 'z' && c >= 'A' && c <= 'Z') is
// logically flawed. A character cannot be both in the range 'a' to 'z'
// (lowercase) and 'A' to 'Z' (uppercase) at the same time.
// This condition will always evaluate to false.
            if ((c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') && !(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                 c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U')) 

   				 {
                count++;
            }
        }
        System.out.print(count);
    }
}
*/


/*
//to print the count of consonants only
public class Pracstring {

    public static void main(String[] args) {
        String inputString = "Hello, world!";
        int consonantCount = countConsonants(inputString);
        System.out.println("Number of consonants in the string: " + consonantCount);
    }

    public static int countConsonants(String str) {
        int count = 0;
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z' && !(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) {
                count++;
            }
        }

        return count;
    }
}
*/

/*
import java.util.Scanner;

public class Pracstring {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Reading the input string
        String s = "TDFHGJMNLI5678p;.,jhg^&*("; 

        String ans = "";

        // Iterating over each character in the string
        for(int i = 0; i < s.length(); i++) {

            // Get the current character
            char ch = s.charAt(i);

            // Check if the character is a vowel or any non-alphabetic character
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || 
               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || 
               !Character.isLetter(ch)) {
                ans += ch; // Append vowels or non-alphabet characters
            }
        }

        // Output the result
        System.out.print(ans);

    }
}

*/


/*
//word manipulation
//swap words by odd and even indices
public class Pracstring {
    public static void main(String[] args) {
        String s = "this is a sample string";
        int c = 0;

        // Count the number of words
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == ' ' && s.charAt(i + 1) != ' ') {
                c++;
            }
        }

        // Determine the number of words (check the first char)
        int res = s.charAt(0) == ' ' ? c : c + 1;
        String[] a = new String[res];

        // Split the string into words
        int st = 0;
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ' || i == s.length() - 1) {
                int end = (i == s.length() - 1) ? i : i - 1;
                String temp = "";
                for (int j = st; j <= end; j++) {
                    temp += s.charAt(j);
                }
                a[index++] = temp;
                st = i + 1;
            }
        }
        

        // Swap words at odd and even indices
        for (int i = 0; i < a.length - 1; i += 2) {
            // Swap a[i] with a[i+1]
            String temp = a[i];
            a[i] = a[i + 1];
            a[i + 1] = temp;
        }

        // Print the result after swapping
        for (String word : a) {
            System.out.print(word + " ");
        }
    }
}
*/


//
//import java.util.Scanner;
//public class Pracstring {
//    public static void main(String[] args) {
//    	Scanner scan = new Scanner(System.in);
//        String s = scan.nextLine(); // Example input
//        int c = 0, min_c = Integer.MAX_VALUE, si = 0, ei = 0, tempsi = 0;
//
//        for (int i = 0; i <= s.length(); i++) {
//            // Check if the current character is not a space or if we are at the end of the string
//            if (i < s.length() && s.charAt(i) != ' ') {
//                c++;
//            } else {
//                // When we hit a space or reach the end of the string
//                if (c > 0 && c < min_c) {
//                    min_c = c;
//                    si = tempsi; // Start index of the shortest word
//                    ei = i - 1;  // End index of the shortest word (i - 1 since i is at space now)
//                }
//                // Reset for the next word
//                c = 0;
//                tempsi = i + 1; // Start of the next word
//            }
//        }
//
//        // Print the shortest word if one was found
//        if (min_c != Integer.MAX_VALUE) {
//            for (int i = si; i <= ei; i++) {
//                System.out.print(s.charAt(i));
//            }
//        } else {
//            System.out.println("No words found.");
//        }
//    }
//}


/*
public class Pracstring {
    public static void main(String[] args) {
        String s = "Find the";
        int c = 0, min_c = Integer.MAX_VALUE, si = 0, ei = 0, tempsi = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                c++;
            } else {
                // track the start of the next word
            

            if (c < min_c && c != 0) {
                min_c = c;
                si = tempsi; // start index of the shortest word
                ei = i-1;      // end index of the shortest word
            } c = 0;
                tempsi = i + 1;
            }
        }

        // Print the shortest word
        for (int i = si; i <= ei; i++) {
            System.out.print(s.charAt(i));
        }
    }
}

*/

public class Pracstring {
    public static void main(String[] args) {
        String s = "your    input   string    here"; // Example input with multiple spaces
        int c = 0;  // Counter for characters

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            // Check if the current character is not a space
            if (currentChar != ' ') {
                System.out.print(currentChar); // Print the character
                c++; // Increment character count
            }

            // If we encounter a space and have counted characters
            if (currentChar == ' ') {
                // Print the count if we had a word before this space
                if (c > 0) {
                    System.out.print(c); // Print the count of characters in the last word
                    System.out.print(" "); // Print a space after the count
                    c = 0; // Reset counter after a space
                }
                System.out.print(currentChar); // Print the space
            }
        }

        // If we ended with a word (not followed by space), print the count for the last word
        if (c > 0) {
            System.out.print(c);
        }
    }
}
