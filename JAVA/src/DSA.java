

//class DSA{
//	public static void main(String[] args) {
////		float a=10.2f;
////		int b=2;
//
//		System.out.println(10.3/2);
//	}
//}





/*

//otp generator
class DSA{
	public static void main(String[] args) {



		String otp="";
		for (int i = 0; i <4; i++) {
			double num=Math.random();
			System.out.println(num);
			num=Math.floor(num*10);
			System.out.println(num);
			

			otp+=(int)num;
		}
	
		System.out.println("\nOTP : "+otp);
		
		System.out.println("\nGets a random number : "+Math.floor(Math.random()*10));
	}
}


*/


/*

//Simplified fraction
class Arvideopra {

	static int gcd(int a,int b)
	{
		if (b==0)
		{
			return a;
		}
		return gcd(b,a%b);
	}
 public static void main(String[] args) {

	 int num=10;
	 int deno=22;
	 int s_num=num/gcd(num,deno);
	 int s_deno=deno/gcd(num,deno);
	 System.out.println(s_num+"/"+s_deno);
 }
 }




*/

/*

//1.itarative FACTORIAl
import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int n=scan.nextInt();
      int res=1;
      for (int i=1;i<=n;i++)
      {
          res*=i;   //short hand assignment

      }
      System.out.println(res);
  }
}


*/

/*
//2.count no.of digits to a number
import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int n=scan.nextInt();
      int count=0;
      while (n>0)
      {
          n=n/10;
          count++;
      }
       System.out.println(count);
  }
}
*/

/*
//3.Trailing Zero's for a factorial number
import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int n=scan.nextInt();
      int res=0;
      int powof5=5;
      while(n/powof5>0)
      {
          res =res+n/powof5;
          powof5=powof5*5;
      }
      System.out.println(res);
  }
}

*/

/*
//3.HCf or gcd
//Gabrial lame
import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int a=scan.nextInt();
      int b=scan.nextInt();
      while(a!=0 && b!=0)
      {
          if (a>b)
          {
              a=a%b;
          }
          else
          {
              b=b%a;
          }
      }
      if(a!=0)
      {
          System.out.println(a);
      }
      else
      {
        System.out.println(b);
      }

  }
}
*/

/*
//4.LCM
import java.util.Scanner;
class hcd {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int a=scan.nextInt();
      int b=scan.nextInt();
      int res=Math.max(a, b);
      while (true) {
          if(res%a==0 && res%b==0)
          {
              break;
          }
          res++;
      }
      System.out.println(res);
    }
}
*/

/*
//LCM
import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int a=5;//scan.nextInt();
      int b=7;//scan.nextInt();
      int res=Math.max(a, b);
      scan.close();
      while(true)
      {
    	  if (res%a==0 && res%b==0)
    	  {
    		  System.out.println(res);
    		  break;
    	  }
    	  res++;
      }
  }
}
*/

/*
//5.LCM
//lcm=(a*b)/gcd(or)hcf
import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int a=scan.nextInt();
      int b=scan.nextInt();
      int mul=a*b;
       int hcf;
      while(a!=0 && b!=0)
      {
          if (a>b)
          {
              a=a%b;
          }
          else
          {
              b=b%a;
          }
      }
      if(a!=0)
      {
          System.out.println(a);
         hcf=a;
      }
      else
      {
        System.out.println(b);
         hcf=b;
      }
       System.out.println("Hcf "+hcf);
      int lcm=mul/hcf;
      System.out.println("Lcm "+lcm);
  }
}*/

/*
//6.To check prime number or not

import java.util.Scanner;
class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int n = scan.nextInt();
      scan.close();  // It's a good practice to close the scanner when done
      if (n <= 1) {
          System.out.println("not");
          return;
      }
      boolean isPrime = true;
      for (int i = 2; i <= n / 2; i++) {
          if (n % i == 0) {
              isPrime = false;
              break;
          }
      }
      if (isPrime) {
          System.out.println("yes");
      } else {
          System.out.println("not");
      }
  }
}

*/
/*
import java.util.Scanner;

class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int n = scan.nextInt();
      scan.close();  // Close the scanner

      // Special cases
      if (n <= 1) {
          System.out.println("false");
          return;
      }
      if (n == 2 || n == 3) {
          System.out.println("true");
          return;
      }
      if (n % 2 == 0 || n % 3 == 0) {
          System.out.println("false");
          return;
      }

      // Check divisibility using 6k ± 1 rule
      for (int i = 5; i * i <= n; i += 6) {
          if (n % i == 0 || n % (i + 2) == 0) {
              System.out.println("false");
              return;
          }
      }

      // If no divisors were found, the number is prime
      System.out.println("true");
  }
}
*/

/*
//to print n prime numbers
import java.util.Scanner;
class DSA {
  public static void main(String[] args){
  Scanner scan = new Scanner(System.in);
  int n=scan.nextInt();
  int num=2;
  int count=0;

 while(count<n)
 {
  boolean isPrime=true;
  for (int i=2;i*i<=num;i++)
   {
      if (num%i==0)
      {
          isPrime=false;

      }
   }
      if (isPrime)
      {
          System.out.print(num+" ");
          count++;
      }
      num++;
   }
 }
}
*/

/*
//to print n prime numbers upto n
import java.util.Scanner;
class DSA {
  public static void main(String[] args){
  Scanner scan = new Scanner(System.in);
  int n=20;//scan.nextInt();
  boolean[] a=new boolean[n+1];
  for (int i = 2; i*i < a.length-1; i++) {
	if(a[i]==false) {
		for(int j=i*i;j<a.length;j=j+i) {
			a[j]=true;
		}
	}
  }
  for(int i=2;i<a.length;i++) {
	  if(a[i]==false) {
		  System.out.print(i+" ");
	  }
  }
 }
}
*/

/*

//to print prime numbers from n1 to n2
import java.util.Scanner;
class DSA {
  public static void main(String[] args){
  Scanner scan = new Scanner(System.in);
  int n1=10;//scan.nextInt();
  int n2=20;
  boolean[] a=new boolean[n2+1];
  for (int i = 2; i*i <a.length; i++) {
	if(a[i]==false) {
		for(int j=i*i;j<a.length;j=j+i) {
			a[j]=true;
		}
	}
  }
  for(int i=n1;i<a.length;i++) {
	  if(a[i]==false) {
		  System.out.print(i+" ");
	  }
  }
 }
}
*/

//<------------------------------------------------BIT MANIPULATION---------------------------------------------------------->

/*
class DSA {
 public static void main(String[] args) {
//		 System.out.println(36 | 1<<3);
//		 System.out.println(36 | 1<<3);
	 int n=36;
	 String b="";
	 while(n>=1)
	 {
		 int x=n%2;
		 n/=2;
		 b=x+b;
	 }
	 System.out.println(b);
	 String bin="100100";
	 int res=0;
	 int pow2=1;
	 for (int i = bin.length()-1; i >=0 ; i--) {
		if(bin.charAt(i)=='1')
		{
			res+=pow2;
		}
		pow2*=2;
	}
	 System.out.println(res);
 }
}

*/
/*
//8.BIT MANIPULATION(17-8-24)


//decimal to binary &vice versa
import java.util.Scanner;

class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      System.out.println("Enter a number ");
      int dec = scan.nextInt();
      String bi="";

      while(dec>=1)
      {
          int x=dec%2;
          dec=dec/2;
          bi=x+bi;
      }
      System.out.println("Decimal to Binary:-"+bi);
      int deci=0;
      int powof2=1;
      for (int i=bi.length()-1;i>=0;i--)
      {
          if (bi.charAt(i)=='1')
          {
              deci=deci+powof2;
          }
          powof2=powof2*2;
      }
      System.out.println("Binary to Decimal:-"+deci);

  }
}*/

/*
//9.To get Right Most Set Bit for a given number
import java.util.Scanner;

class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      System.out.println("Enter a number ");
      int n=scan.nextInt();//Enter a number:32768 o/p=16  User program finished
      if (n==0)
      {
          System.out.println("-1");
      }
      int m=1;
      int tPos=1;
      while((n&m)==0)
      {
          m=m<<1;
          tPos++;
      }
      System.out.println(tPos);
  }
}*/

/*
//10.optimized method for "Right Most Set Bit"
import java.util.Scanner;

class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      System.out.println("Enter a number ");
      int n=40;//scan.nextInt();
      if (n==0)
      {
          System.out.println("-1");
      }
      if(n>0)
      {
      double res =(Math.log10(n^(n&(n-1))))/Math.log10(2)+1;
      System.out.println(res);
  }
  }
}

*/

/*
//Reversing a binary bits
import java.util.Scanner;

class DSA {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
      int n=scan.nextInt();
      int f=31,l=0;
      int rev=0;
      while (f>l)
      {
          if ((n &( 1 << f))!=0 )
          {
              rev=rev | (1<<l);
          }
          if ((n & (1<<l))!=0)
          {
              rev=rev | (1<<f);
          }
          f--;
          l++;
      }
      System.out.println(n);
       System.out.println("n   "+Integer.toBinaryString(n));
      System.out.println("rev "+Integer.toBinaryString(rev));
      System.out.println(rev);

  }
}
*/

/*
OUTput
User program
n=101
n-binary = 1100101
rev-binary = 10100110
rev.no=166
*/

/*
//max bitwise AND value in an array of 2 elements
public class DSA {
  public static void main(String[] args) {
      int[] ar = {16, 9, 6, 13};
      int mask = 0;
      int res = 0;

      for (int i = 31; i >= 0; i--) {
          mask = (1 << i) | res;
          int count = 0;

          for (int j = 0; j < ar.length; j++) {
              if ((mask & ar[j]) == mask) {
                  count++;
              }
          }

          if (count >= 2) {
              res = mask;
          }
      }

      System.out.println(res);  // Output should be 9
  }
}
*/

/*
//max bitwise AND value in an array of 2 elements
public class DSA {
  public static int maxAndValue(int[] ar) {
      int mask=0;
      int res=0;
   for (int i=ar.length-1;i>=0;i--)
      {
          mask=1<<i|res;
         int c= checkBits( ar, mask);
          if (c>=2)
          {
              res=res|mask;
          }
      }
      return res;
  }
  public static int checkBits(int[] ar, int mask) {
       int c=0;
          for (int j=0;j<ar.length;j++)
          {
              if (mask==(mask&(ar[j])))
              {
                  c++;
              }
          }
          return c;
  }


  public static void main(String[] args) {

      int [] ar={16,6,9,13};
      System.out.println(maxAndValue(ar));


  }
}
 */

/*
//checks the given number is a power of 4 or not
public class DSA {
    public static boolean isPowerOfFour(int n) {

        // Check if n is positive, a power of 2, and its set bit is in an even position

        return n > 0 && (n & (n - 1)) == 0 && (n & 0xAAAAAAAA) == 0;
    }

    public static void main(String[] args) {
        int n = 32;  // Example input

        if (isPowerOfFour(n)) {
            System.out.println(n + " is a power of 4.");
        } else {
            System.out.println(n + " is not a power of 4.");
        }
    }
}
*/

/*
//swap even and odd st bits
public class DSA {
	static void swap(int n) {
		System.out.println((n&0xaaaaaaaa)>>>1 | (n&0x55555555)<<1); //0xaaaaaaaa-even set bits  && 0x55555555- odd set bits
	}
	public static void main(String[] args) {
		 int n=181;
		 swap(n);
	}
}
*/

/*
//count no of set bits
public class DSA {
	public static void main(String[] args) {
		int n=101;
		int c=0;
		while(n>0) {
			n=(n&(n-1));
			c++;
		}
		System.out.println(c);
	}
}

*/
 
/*
//consecutive set bits in a number
public class DSA {
	public static void main(String[] args) {
		int n=110;
		int c=0;
		while(n>0) {
			n=(n& n<<1);
			c++;
		}
		System.out.println(c);
	}
}

*/


/*

//MULTIPLICATION without "*" operator

public class DSA {
	public static void main(String[] args) {
		int a=-5,b=-4;
		int absB=Math.abs(b);
		int res=0;
		while(absB>0) {
			if((absB&1)!=0) {//checks even or odd 0-even, 1-odd
				res+=a;
			}
			a=a<<1;//multiplication of 2
			absB=absB>>1;//division of 2
		}

		res=((a<0 && b<0)|| (a>0 && b<0))?-res:res;
		System.out.println(res);
//		if((a<0 && b<0)|| a>0 && b<0) {
//			System.out.println(-res);
//		}
//		else {
//			System.out.println(res);
//		}

	}
}

*/


//-----------------------------------------------------------RECURSIONS---------------------------------------------------->

/*
//1 2 3 4 5
import java.util.Scanner;
public class DSA {
  public static void  fun(int n) {
     if(n==0){
     return ;
     }
     fun(n-1);
     System.out.print(n+" ");
     }
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int n=5;
         fun(n);
    }
}
*/

/*
//sum of n numbers
import java.util.Scanner;
public class DSA {
  public static int  printN_Sum(int n,int sum) {
     if(n==0){
     return sum;
     }
     return printN_Sum(n-1,sum+(n));

     }
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int n=5;
         int sum=0;
         System.out.println(printN_Sum(n,sum));
    }
}
*/

/*
//sum of n numbers
import java.util.Scanner;
public class DSA {
  public static int  printN_Sum(int n) {
     if(n==0){
     return 0;
     }
     return printN_Sum(n-1)+n;

     }
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int n=5;
         int sum=0;
         System.out.println(printN_Sum(n));
    }
}

/*
//recurssion of gcd
import java.util.Scanner;
public class DSA {

	static int gcd(int a,int b)
	{
		if (b==0)
		{
			return a;
		}
		return gcd(b,a%b);
	}
	public static void main(String[] args)
	{
		int num=10;
		 int deno=20;
		 System.out.println(gcd(num,deno));
}
}
*/

/*
//FACTORIAL
import java.util.Scanner;
public class DSA {
  public static int fac(int n) {
      if (n==1 || n==0)
      {
          return 1;
      }
      return n*fac(n-1);
  }
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      System.out.println(fac(n));
  }
}
*/

/*

//FIBONACCI SERIES
import java.util.Scanner;
public class DSA {
    public static int   fibo(int n) {
        if (n==1 || n==0)
        {
            return 1;
        }
        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       System.out.println(fibo(n));
    }
}

*/

/*
//FIBONACCI SERIES
import java.util.Scanner;
public class DSA {
    public static int   fibo(int n) {
    	if (n==0)
        {
            return 0;
        }
        if (n==1 || n==2)
        {
            return 1;
        }
        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=5;
        for (int i = 0; i <n; i++) {
			System.out.print(fibo(i)+" ");
		}
    }
}
*/

/*
//fibonacci series-recurrsion
public class DSA
{
	static void printFibo(int a,int b,int n)
	{
		if (n==0)
		{
			return;
		}
		int c=a+b;
		System.out.print(" "+c);
		printFibo(b,c,n-1);
	}
	public static void main(String[] args) {
		int a=0;
		int b=1;
		System.out.print(a+" "+b);
		int n=5;
		printFibo(a,b,n-2);

	}
}
*/

/*
//fibonacci series
public class DSA
{
	public static void main(String[] args) {
		int a=0;
		int b=1;
		System.out.print(a+" "+b);
		int n=5;
		for (int i = 0; i < n-2; i++) {
			int c=a+b;
		System.out.print(" "+c);
		a=b;
		b=c;
		}
	}
}
*/

/*
//power calculation --> x power y
public class DSA
{
	static long  powerOf(int x,int y)
	{
		if (y==0)
		{
			return 1;
		}
//		return powerOf(x,y-1)*x;  //brute force approach
		if(y%2==0)
		{
			long  res=powerOf(x,y/2);
			return res*res;
		}
		else
		{
			long  res=powerOf(x,y/2);
			return res*res*x;
		}

	}
	public static void main(String[] args) {
	int x=2;//if x=0,res=0
	int y=3;
	System.out.println(powerOf(x,y));
	}
}
*/

/*
//sum of digits & count digits
import java.util.Scanner;
public class DSA {
    public static int   sumOfDigits(int n) {
        if (n==0)
        {
            return 0;
        }
        return sumOfDigits(n/10)+(n%10);
    }
    public static int countDigits(int n) {
        if (n==0)
        {
            return 0;
        }
        return countDigits(n/10)+1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       System.out.println("sum of digits="+sumOfDigits(n));
       System.out.println("no.of digits="+countDigits(n));
    }
}
*/
/*
// reverse String
import java.util.Scanner;
public class DSA {
    public static String revString(String s,String r,int n) {
        if (n==-1)
        {
            return r;
        }
        return revString(s,r+s.charAt(n),n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s =sc.next();
        String r="";
        int i=s.length()-1;
       System.out.println(revString(s,r,i));
    }
}
*/

/*
// reverse String
import java.util.Scanner;
public class DSA {
    public static void revString(String s,int n) {
        if (n==s.length())
        {
            return;
        }

        revString(s,n+1);
        System.out.print(s.charAt(n));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s ="hekko";
        String r="";
        int i=0;
       revString(s,i);
    }
}
*/

/*
// checkPalindromeString
import java.util.Scanner;
public class DSA {
    public static boolean checkPalindromeString(String s,int st,int end) {
    	 if(st>=end)
        {
        	return true;
        }
        if (s.charAt(st)!=s.charAt(end))
        {
            return false;
        }

        return checkPalindromeString(s,st+1,end-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s =sc.next();
        String r="";
        int i=0;
        int j=s.length()-1;
       System.out.println(checkPalindromeString(s,i,j));
    }
}
*/
/*
//sumOfElements
import java.util.Scanner;
public class DSA {
    public static int sumOfElements(int[] a,int sum,int n) {
        if (n==a.length)
        {
            return sum;
        }
        return sumOfElements(a,sum+a[n],n+1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] a= {1,2,3,4,5};
        int n=0;
        int sum=0;
       System.out.println("sum of elements= "+sumOfElements(a,sum,n));

    }
}
*/
/*
//sumOfElements
import java.util.Scanner;
public class DSA {
    public static int sumOfElements(int[] a,int n) {
        if (n==a.length)
        {
            return 0;//
        }
        return sumOfElements(a,n+1)+a[n]; //
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] a= {1,2,3,4,5};
        int n=0;
        int sum=0;
       System.out.println("sum of elements= "+sumOfElements(a,n));

    }
}
*/
//josephus problem

/*
 //to print pair of elements which are equal to sum (with out duplicates)

import java.util.HashSet;
public class DSA {
	  public static void main(String[] args) {

	  int[] a= {10,20,5,15};
	  int sum=25;
	  int c=0;
	  HashSet<String> seenPairs=new HashSet<>();//unique type of data store
	  for (int i=0;i<a.length;i++)
	  {
		  for (int j=i+1;j<a.length;j++)
		  {
		  if(a[j]+a[i]==sum)
		  {
			 String pair=Math.min(a[i],a[j]) +","+Math.max(a[i],a[j]);
			 if(!seenPairs.contains(pair))
			  {
			  System.out.println(a[i]+" "+a[j]+" ");
			  seenPairs.add(pair);
			  c++;
			  }
		  }
		  }
		  }
	 System.out.println("For sum "+ sum +" the above are the "+c+" pairs without duplicates" );
	  }
}
*/

/*
//Tower of Hanoi
public class DSA {
	static void towerHanoi(int n,String s,String a,String d)
	{
		if (n==1)
		{
			System.out.println(n+"from"+s+"to" +d);
			return;
		}
		towerHanoi(n-1,s,d,a);
		towerHanoi(1,s,a,d);
		towerHanoi(n-1,a,s,d);
	}
    public static void main(String[] args) {
    	int n=3;
    	towerHanoi(n,"A","B","C");
    }
}
//tap solution
//1fromAtoC
//1fromAtoB
//1fromCtoB
//1fromAtoC
//1fromBtoA
//1fromBtoC
//1fromAtoC
/*


/*
//APNA COLLEGE CHANNEL
//1fromAtoC
//2fromAtoB
//1fromCtoB
//3fromAtoC
//1fromBtoA
//2fromBtoC
//1fromAtoC

public class DSA {
    static void towerHanoi(int n, String s, String a, String d) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + s + " to " + d);
            return;
        }
        // Move n-1 disks from source to auxiliary, using destination as temporary
        towerHanoi(n - 1, s, d, a);
        // Move the nth disk from source to destination
        System.out.println("Move disk " + n + " from " + s + " to " + d);
        // Move n-1 disks from auxiliary to destination, using source as temporary
        towerHanoi(n - 1, a, s, d);
    }

    public static void main(String[] args) {
        int n = 3; // Number of disks
        towerHanoi(n, "A", "B", "C"); // A is the source, B is the auxiliary, C is the destination
    }
}
*/

/*
//remove duplicates of the string elements
public class DSA {
	static boolean[] map= new boolean[26];
	static void removeDuplicates(String s,int i,String resString)
	{
		if (i==s.length())
		{
			System.out.println(resString);
			return;
		}
		char cur_char=s.charAt(i);
		if(map[cur_char-'a'])
		{
			removeDuplicates(s,i+1,resString);
		}
		else
		{
			resString+=cur_char;
			map[cur_char-'a']=true;
			removeDuplicates(s,i+1,resString);

		}
	}

	public static void main(String[] args) {
		String s="abcdabcdefabcdefaaefaabcdefa";//abcdefa
		removeDuplicates(s,0,"");
	}
}
*/

/*
//move all the 'x' to the end of the string
public class DSA {
	static void moveAllX(String s,int i,int c,String res)
	{
		if (i==s.length())
		{
			for(int j=0;j<c;j++)
			{
				res+='x';
			}
			System.out.println(res);
			return;
		}
		char ch=s.charAt(i);
		if(ch=='x')
		{
			c++;
			moveAllX(s,i+1,c,res);
		}
		else
		{
			res+=ch;
			moveAllX(s,i+1,c,res);
		}
	}
	public static void main(String[] args) {
		String s="xxxuhghfxxxhghjg";
		moveAllX(s,0,0,"");
	}
}
*/

/*
//subsequence of the string
public class DSA {
	static void subSequence(String s,int i,String res)
	{
		if(i==s.length())
		{
			System.out.println(res);
			return;
		}
		char ch=s.charAt(i);
		subSequence(s,i+1,res+ch);
		subSequence(s,i+1,res);
	}
	public static void main(String[] args) {
		String s="abc";
		subSequence(s,0,"");
	}
}

*/

/*
//unique subsequence of the string
import java.util.HashSet;
public class DSA {
	static void subSequence(String s,int i,String res,HashSet<String> set)
	{
		if(i==s.length())
		{
			if(set.contains(res))
			{
				return;
			}
			else
			{
				System.out.println(res);
				set.add(res);
				return;
			}

		}
		char ch=s.charAt(i);
		subSequence(s,i+1,res+ch,set);
		subSequence(s,i+1,res,set);
	}
	public static void main(String[] args) {
		String s="aaa";
		HashSet<String> set=new HashSet<>();
		subSequence(s,0,"",set);
	}
}

*/

/*
//letter combination of phone keypad
public class DSA {
	static String keypad[]= {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
	static void printKeyCombo(String s,int idx,String ans )
	{
		if (idx==s.length())
		{
			System.out.println(ans);
			return;
		}
		char ch=s.charAt(idx);
		String key=keypad[ch-'0'];
		for (int i=0;i<key.length();i++)
		{
			printKeyCombo(s,idx+1,ans+key.charAt(i));
		}
	}
	public static void main(String[] args) {
		String s="23";
		printKeyCombo(s,0,"");

	}
}
*/

/*
//String permutations
public class DSA {
	static void printPermutations(String s,String permut)
	{
		if(s.length()==0)
		{
			System.out.println(permut);
			return;
		}
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			String newStr=s.substring(0,i)+s.substring(i+1);
			printPermutations(newStr,permut+ch);
		}
	}
	public static void main(String[] args) {
		String s="abc";
		printPermutations(s,"");
	}
}

*/

/*
//count maze paths to reach end
public class DSA {
	static int countPaths(int i,int j,int m,int n)
	{
		if(i==m || j==n)
		{
			return 0;
		}
		if(i==m-1 && j==n-1)
		{
			return 1;
		}
		int rightpaths=countPaths(i,j+1,m,n);//moves right side(j+1) -->
		int downpaths=countPaths(i+1,j,m,n);// moves downwards(i+1)
		return rightpaths+downpaths;
	}
	  public static void main(String[] args) {
		  int m=3,n=3;
		  System.out.println(countPaths(0,0,m,n));
	  }
}
*/

/*
//count no of ways in which you can invite n people in solo or pairs

public class DSA {
	static int callGuests(int n)
	{
		if(n<=0)
		{
			return 1;
		}
		int ways_Solo=callGuests(n-1);
		int ways_Pairs=(n-1)*callGuests(n-2);
		return ways_Solo+ways_Pairs;
	}
	public static void main(String[] args) {
		int n=5;
		System.out.println(callGuests(n));
	}
}
*/

//1st and last  of an elements in the string

/*
//subset of sum
public class DSA {
	static int countSets(int[] a,int sum,int i)
	{
		if (sum==0)
		{
			return 1;
		}
		if (sum<0)
		{
			return 0;
		}
		if (i==a.length)
		{
			return 0;
		}
		return countSets(a,sum-a[i],i+1) + countSets(a,sum,i+1);
	}

	  public static void main(String[] args) {

	  int[] a= {10,20,15,5};
	  int sum=25;
	  System.out.println(countSets(a,sum,0));

	  }
}
*/

/*
//balanced parentheses

//Automatic Unwinding of Recursion:(Without return statement it works)
//
//Once the base case is met (i == a.length), the recursive function prints the array and
//reaches the end of that particular call. After that, it automatically unwinds
//(i.e., finishes the current recursion and returns to the previous function call).
//The "return" at the end of a function call in recursion (even though it's not
//explicitly written) simply means that the current function has finished executing
//and the program continues with the previous stack frame.

public class DSA {
	static void balPar(char[] a,int n,int i,int o,int c) {
		if(i==a.length) {
			System.out.println(a);
			return;
		}
		if(o<n) {
			a[i]='(';
			balPar(a,n,i+1,o+1,c);
		}
		if(c<o) {
			a[i]=')';
			balPar(a,n,i+1,o,c+1);
		}
	}
	public static void main(String[] args) {
		  int n=2;
		  char[] a= new char[n*2];
		  balPar(a,n,0,0,0);
	}
}




*/

/*<------------------------------------------------------ARRAYS DSA------------------------------------------------------------------------------->*/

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

public class DSA {

	//bubble sort
	static void bubbleSort(int[] a) {
		for (int i = 0; i < a.length-1; i++) {
			for (int j = 0; j < a.length-i-1; j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
	}

	//insertion sort
	static void insertionSort(int[] a) {
		for (int i = 1; i < a.length; i++) {
			int j=i-1;
			int key=a[i];
			while(j>=0 && a[j]>key) {
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=key;
		}
	}

	//selection sort
	static void selectionSort(int[] a) {
		for (int i = 0; i < a.length-1; i++) {
			int min_i=i;
			for (int j = i+1; j < a.length; j++) {
				if(a[j]<a[min_i]) {
					min_i=j;
				}
			}
			int temp=a[i];
			a[i]=a[min_i];
			a[min_i]=temp;
		}
	}

	//Quick sort
	static void quickSort(int[] a,int low,int high) {
		if(low<high) {
			int pi=partition(a,low,high);

			quickSort(a, low, pi-1);
			quickSort(a, pi+1, high);
		}
	}

	static int partition(int[] a,int low,int high) {
		int i=low-1;
		int pivot=high;

		for (int j =low; j < high; j++) {
			if(a[j]<=a[pivot]) {
				i++;
				int temp=a[j];
				a[j]=a[i];
				a[i]=temp;
			}
		}

		int temp=a[high];
		a[high]=a[i+1];
		a[i+1]=temp;
		return i+1;
	}

	//merge sort
	static void mergeSort(int[] a) {
		if(a.length<2) {
			return;
		}
		int mid=a.length/2;
		int[] leftHalf=new int[mid];
		int[] rightHalf=new int[a.length-mid];

		for (int i = 0; i < leftHalf.length; i++) {
			leftHalf[i]=a[i];
		}
		for (int i = mid; i < a.length; i++) {
			rightHalf[i-mid]=a[i];
		}

		mergeSort(leftHalf);
		mergeSort(rightHalf);

		merge(a,leftHalf,rightHalf);
	}
	static void merge(int[] a,int[] leftHalf,int[] rightHalf) {
		int leftSize=leftHalf.length,rightSize=rightHalf.length;
		int leftIndex=0,rightIndex=0,arrayIndex=0;
		while(leftIndex<leftSize && rightIndex<rightSize) {
			if(leftHalf[leftIndex]<=rightHalf[rightIndex]) {
				a[arrayIndex++]=leftHalf[leftIndex++];
			}
			else{
				a[arrayIndex++]=rightHalf[rightIndex++];
			}
		}
		while(leftIndex<leftSize) {
			a[arrayIndex++]=leftHalf[leftIndex++];
		}
		while(rightIndex<rightSize) {
			a[arrayIndex++]=rightHalf[rightIndex++];
		}
	}

	//heap sort
	static void heapSort(int[] a) {
		int n=a.length;
		for (int i = a.length/2-1; i >=0 ; i--) {
			heapify(a,i,a.length);
		}
		for (int i = a.length-1; i >=0 ; i--) {
			int temp=a[i];
			a[i]=a[0];
			a[0]=temp;
			heapify(a,0,i);
		}
	}
	static void heapify(int[] a,int i,int n) {
		int largest=i;
		int left=2*i+1;
		int right=2*i+2;
		if(left<n && a[left]>a[largest]) {
			largest=left;
		}
		if(right<n && a[right]>a[largest]) {
			largest=right;
		}

		if(largest!=i) {
			int temp=a[i];
			a[i]=a[largest];
			a[largest]=temp;
			heapify(a, largest, n);
		}
	}


	static void printArray(int[] a) {
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int[] a= {3,-1,-199,4,5,9,8,7,6,199,0,22,-23,2};
//		bubbleSort(a);
//		printArray(a);
//		insertionSort(a);
//		printArray(a);
//		selectionSort(a);
//		printArray(a);
//		quickSort(a, 0, a.length-1);
//		printArray(a);
//		mergeSort(a);
//		printArray(a);
		heapSort(a);
		printArray(a);
	}

}



*/

/*
//1.BINARY SEARCH
import java.util.Scanner;
public class DSA {

	static int binarySearch(int[] a,int key)
	{
		int f=0,l=a.length-1,mid=0;
		while(f<=l)
		{
			mid=(f+l)/2;
			if (key==a[mid])
			{
				return mid;
			}
			else if (key <a[mid])
			{
				l=mid-1;
			}
			else
			{
				f=mid+1;
			}
		}
		return -1;
	}


	public static void main(String[] args)
	{


//        int[] a=new int[n];
//        for (int i=0;i<a.length;i++)
//        {
//        	a[i]=sc.nextInt();
//        }
//        int key=sc.nextInt();
		int[] a= {1,2,4,5,6};
        int key=3;
        System.out.println(binarySearch(a,key));

	}
}
*/

/*
//2.Bit0nic point search

public class DSA {
	static int ascendingBinary(int[] a,int range,int key)
	{
		int f=0,l=range-1,m=0;
		while(f<=l)
		{
			m=(f+l)/2;
			if (key==a[m])
			{
				return m;
			}
			else if(key<a[m])
			{
				l=m-1;
			}
			else
			{
				f=m+1;
			}
		}
		return -1;
	}
	static int descendingBinary(int[] a,int range,int key)
	{
		int f=range+1,l=a.length-1,m=0;
		while(f<=l)
		{
			m=(f+l)/2;
			if (key==a[m])
			{
				return m;
			}
			else if(key<a[m])
			{
				f=m+1;
			}
			else
			{
				l=m-1;
			}
		}
		return -1;
	}
	static int findbitonic(int[] a)
	{
		int l=0,r=a.length-1,m=0;
		while(l<=r)
		{
			m=(l+r)/2;
			if (a[m]>a[m-1] && a[m]>a[m+1])
			{
				return m;
			}
			else if(a[m]>a[m-1] && a[m]<a[m+1])
			{
				l=m;
			}
			else
			{
				r=m;
			}
		}
		return -1;
	}
	static int searchBitonic(int[] a,int key,int range)
	{
		if (key ==a[range])
		{
			return range;
		}
		if(key>a[range])
		{
			return -1;
		}
		 int res1=ascendingBinary(a,range,key);
		 if (res1!=-1)
		 {
			 return res1;
		 }
		 int res2=descendingBinary(a,range,key);
		 if (res2!=-1)
		 {
			 return res2;
		 }
		return -1;
	}
	public static void main(String[] args)
	{
		int[] a= { 1,2,4,5,6,8,7,6,3};
		int key =7;
		int range=findbitonic(a);
		System.out.println(searchBitonic(a,key,range));

	}
}
*/

/*
//3.Counting the smaller or equal  elements to a key
public class DSA {
	static int countSmallElements(int[] a,int key)
	{
		int l=0,h=a.length-1,m=0;
		while(l<=h)
		{
			m=(l+h)/2;
			if (a[m]==key)
			{
				while(a[m+1]==key && a[m+1]<a.length)
				{
					m++;
				}
				break;
			}
			else if (key <a[m])
			{
				h=m-1;
			}
			else
			{
				l=m+1;
			}
		}
		if (a[m]>key)
		{
			return m;
		}
		else
		{
			return m+1;
		}
	}
	public static void main(String[] args)
	{
		int[] a= { 2,3,4,5,5,5,5,6,7,8,10,20,45,66};
		int key=5;
		System.out.println(countSmallElements(a,key));
	}
}

*/

/*
//4.Finding 1st and last positions of an array
import java.util.Arrays;
public class DSA {
	static int[] firstLastIndex(int[] a,int target)
	{
		int l=0,h=a.length-1,mid=0;
		int[] res= {-1,-1};
		while(l<=h)
		{
			mid=(l+h)/2;
			if (target==a[mid])
			{
				res[0]=mid;
				h=mid-1;
			}
			else if (target <a[mid])
			{
				h=mid-1;
			}
			else
			{
				l=mid+1;
			}
		}
		 l=0;
		 h=a.length-1;
		 mid=0;
		while(l<=h)
		{
			mid=(l+h)/2;
			if (target==a[mid])
			{
				res[1]=mid;
				l=mid+1;
			}
			else if (target <a[mid])
			{
				h=mid-1;
			}
			else
			{
				l=mid+1;
			}
		}
		return res;
	}

	public static void main(String[] args)
	{
		int[] a= { 2,3,4,5,5,5,5,6,7,8,10,20,45,66};
		int target=5;

//		System.out.println(firstLastIndex(a,target));
//		output --[I@24d46ca6--without performing the loop to read arrays we get
//		 printing the reference of the array object rather than its contents. This is because System.out.println called on an
//		  array directly prints the default string representation of the array object, which includes the type of the array and
//		   its hash code.
//
//		int[] result = firstLastIndex(a, target);
//		System.out.println(Arrays.toString(result)); // Use Arrays.toString to print array contents

        int[] result = firstLastIndex(a, target);//you should use for loop to read all elements for arrays;
        for(int i=0;i<result.length;i++)
        {
        System.out.print(result[i]+" ");// 3 6
        }
	}
}
*/

/*


//5.Search element  in rotated array

public class DSA {
	static int searchInRotated(int[] r,int target)
	{
		int l=0,h=r.length-1,m=0;
		while(l<=h)
		{
			m=(l+h)/2;
			if (r[m]==target)
			{
				return m;
			}
			else if(r[l]<=r[m])
			{
				if (target>=r[l] && target<r[m])
				{
					h=m-1;
				}
				else
				{
					l=m+1;
				}
			}
			else
			{
				if (target<=r[h] && target>r[m])
				{
					l=m+1;
				}
				else
				{
					h=m-1;
				}
			}
		}
		return -1;
	}

		public static void main(String[] args)
		{
//			int[] a= {1,2,3,4,5,6,7,8}; //sorted array
			int[] r= {3,4,5,6,7,8,1,2};//rotated array
//			int[] r= {8,1,2,3,4,5,6,7};//rotated array
			int target =5;
			System.out.println(searchInRotated(r,target));
		}
}

*/

/*
//6.Woodcutting at correct right
public class DSA {
	static int findWoodCut(int[] ht,int m)
	{
		int wc=0;
		for (int i=0;i<ht.length;i++)
		{
			if(ht[i]>m)
			{
				wc=wc+(ht[i]-m);
			}
		}
		return wc;
	}

	static int findMachineHeight(int[] ht,int need)
	{
		int max=0;
		for (int i=0;i<ht.length;i++)
		{
			if (ht[i]>max)
			{
				max=ht[i];
			}
		}
		int l=0,h=max,m=0;
		while(l<=h)
		{
			m=(l+h)/2;
			int wc=findWoodCut(ht,m);
			if (wc==need ||l==m)
			{
				return m;
			}
			else if(wc>need)
			{
				l=m;
			}
			else
			{
				h=m;
			}
		}
		return -1;
	}
	public static void main(String[] args)
	{
		int[] h= {20,15,17,10};
		int need=8;
		System.out.println(findMachineHeight(h,need));
	}
}
*/

/*
//7.Median of 2 sorted arrays in O(logm)

public class DSA {

	static float findMedian(int[] ar1,int[] ar2)
	{
		if (ar1.length>ar2.length)
		{
			return findMedian(ar2,ar1);
		}
		int l=0,h=ar1.length;
		while(l<=h)
		{
			int m1=(l+h)/2;
			int m2=((ar1.length+ar2.length)+1)/2-m1;

			int l1=(m1==0)?Integer.MIN_VALUE:ar1[m1-1];
			int r1=(m1==ar1.length)?Integer.MAX_VALUE:ar1[m1];
			int l2=(m2==0)?Integer.MIN_VALUE:ar2[m2-1];
			int r2=(m2==ar2.length)?Integer.MAX_VALUE:ar2[m2];
			if (l1<=r2 && l2<=r1)
			{
				if ((ar1.length+ar2.length)%2==0)
				{
					return (float)(Math.max(l1, l2)+Math.min(r1, r2))/2;
				}
				else
				{
					return (float)Math.max(l1, l2);
				}
			}
			else if(l2>r1)
			{
				l=m1+1;
			}
			else
			{
				h=m1-1;
			}
		}
		return 0.0f;
	}
	public static void main(String[] args)
	{
		int[] ar1= {1,3,5,11};
		int[] ar2= {2,6,12,16,19,25};
		System.out.println(findMedian(ar1,ar2));
	}
}
*/

/*
//8.Allocate Books

public class DSA {

	static boolean isPossibleSol(int[] a,int b,int m)
	{
		int students=1;
		int spc=0;
		for (int i=0;i<a.length;i++)
		{
			if (a[i]>m)
			{
				return false;
			}
			if (spc+a[i]<=m)
			{
				spc=spc+a[i];
			}
			else
			{
				students++;
				if (students>b)
				{
					return false;
				}
				else
				{
					spc=a[i];
				}
			}
		}
		return true;
	}

	static int maxPage(int[] a,int b)
	{
		if (b>a.length)
		{
			return -1;
		}
		int l=a[0],h=0;
		for (int i=0;i<a.length;i++)
		{
			if (a[i]<l)
			{
				l=a[i];
			}
			h=h+a[i];
		}
		int res=0;
		while(l<=h)
		{
			int m=(l+h)/2;
			if (isPossibleSol(a,b,m))
			{
				res=m;
				h=m-1;
			}
			else
			{
				l=m+1;
			}
		}
		return res;
	}
	public static void main(String[] args)
	{
		int[] a= {12,34,67,90};//output is 113 when be is 2
		int b=2;
		System.out.println(maxPage(a,b));
	}

}

*/

/*


//Painter's Partition
public class DSA {

	static boolean isPossibleSol(int[] a,int b,int m)
	{
		int students=1;
		int spc=0;
		for (int i=0;i<a.length;i++)
		{
			if (a[i]>m)
			{
				return false;
			}
			if (spc+a[i]<=m)
			{
				spc=spc+a[i];
			}
			else
			{
				students++;
				if (students>b)
				{
					return false;
				}
				else
				{
					spc=a[i];
				}
			}
		}
		return true;
	}

	static int maxPage(int[] a,int b,int units)
	{
		if (b>a.length)
		{
			return -1;
		}
		int l=0,h=0;//low is 0 b/c in the they didn't mention painter at least one board so starting form zero
		for (int i=0;i<a.length;i++)
		{
//			if (a[i]<l)
//			{				//same as allocate books
//				l=a[i];
//			}
			h=h+a[i];//sum of the array elements is high i.e 100
		}
		int res=0;
		while(l<=h)
		{
			int m=(l+h)/2;
			if (isPossibleSol(a,b,m))
			{
				res=m;
				h=m-1;
			}
			else
			{
				l=m+1;
			}
		}
		return res*units;
	}
	public static void main(String[] args)
	{
		int[] a= {10,20,30,40};//output is 113 when be is 2
		int units=2;
		int b=2;
		System.out.println(maxPage(a,b,units));
	}

}



//l	h	m
//0	100	50
//51	100	75
//51	74	62
//51	61	56
//57	61	59
//60	61	60
//60	60	60
//60	59     l>h terminate


*/

/*
//9.Minimum no.of days to make bouquets
public class DSA {
		static boolean isPossibleSolution(int[] a,int boq,int flowers,int m)
		{
			int adj=0,bc=0;
			for(int i=0;i<a.length;i++)
			{
				if (a[i]<=m)
				{
					adj++;
					if (adj==flowers)
					{
						bc++;
						if (bc==boq)
						{
							return true;
						}
						else
						{
							adj=0;
						}
					}
				}
				else
				{
					adj=0;
				}
			}
			return false;
		}

		public static int findMinDays(int[] a,int boq,int flowers)
		{
			if (boq*flowers>a.length)
			{
				return -1;
			}
			int l=a[0],h=a[0],m=0;
			for (int i=0;i<a.length;i++)
			{
				if (a[i]<l)
					l=a[i];
				if (a[i]>h)
					h=a[i];
			}
			int res=-1;
			while(l<=h)
			{
				m=(l+h)/2;
				if (isPossibleSolution(a,boq,flowers,m)==true)
				{
					res=m;
					h=m-1;
				}
				else
				{
					l=m+1;
				}
			}
		return res;
		}
	public static void main(String[] args)
	{
		int[] a= {2,5,2,9,3,10,4,6,5,6};//output is 9
		int boq=4;
		int flowers=2;
		System.out.println(findMinDays(a,boq,flowers));
	}
}

*/
/*
//10.remove duplicates in a sorted array
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {1,1,2,2,3,4,4};//output=1 2 3 4
		int rd=0;
		for (int i=1;i<a.length;i++)
		{
			if (a[i]!=a[rd])
			{
				rd++;
				a[rd]=a[i];
			}
		}
		for (int i=0;i<rd+1;i++)
		{
			System.out.print(a[i]+" ");
		}

	}
}
*/

/*
//11.reverse a sorted array
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {1,1,2,2,3,4,4};//output=4 4 3 2 2 1 1
		int st=0;
		int end=a.length-1;
		while(st<end)
		{
			int temp=a[st];
			a[st]=a[end];
			a[end]=temp;
			st++;
			end--;
		}
		for (int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}
*/

/*
//12.move non zero elements

public class DSA {
	static void moveZeros(int[] a)
	{
		int len=a.length;
		if (len==0 || len==1)
		{
			return;
		}
		int nz=0,z=0;
		while(nz<len)
		{
			if (a[nz]==0)
			{
				int temp=a[nz];
				a[nz]=a[z];
				a[z]=temp;
				nz++;
				z++;
			}
			else
			{
				nz++;
			}
		}
	}
	public static void main(String[] args)
	{
		int a[]= {0,2,3,0,7,0};
		moveZeros(a);
		for (int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}

*/

/*
//move non zero elements
public class DSA {

	public static void main(String[] args)
	{
		int a[]= {0,2,3,0,7,0};
		int c=0,i=0;
		while(i<a.length)
		{
			if (a[i]==0) {
				i++;
			} else {
				a[c++]=a[i++];
			}
		}
		while(c<a.length) {
			a[c++]=0;
		}

		for (int i1=0;i1<a.length;i1++)
		{
			System.out.print(a[i1]+" ");
		}
	}
}
*/

/*
//move non zero elements
public class DSA {

	public static void main(String[] args)
	{
		int a[]= {0,2,3,0,7,0};
		int c=0;
		for (int i = 0; i < a.length; i++)
		{
			if (a[i]!=0) {

				a[c++]=a[i];
			}
		}
		for (int j = c; j < a.length; j++)
		{
			a[j]=0;
		}
		for (int j = 0; j < a.length; j++)
		{
			System.out.print(a[j]+" ");
		}

	}
}


*/

/*
//sub array of an array
public class DSA {
	public static void main(String[] args)
	{
		int a[] = {1,2,3,4,5};
		int key=9;

		for (int i=0;i<a.length;i++)
		{

			for (int j=i;j<a.length;j++)
			{
				int sum=0;
				for (int k=i;k<=j;k++)
				{


					System.out.print(a[k]+" ");
				}
				System.out.println();


			}


		}
	}
}
*/

/*
//sub array sum equals to K value
public class DSA {
	public static void main(String[] args)
	{
		int a[] = {1,2,3,4,5};
		int key=9;
		int c=0;
		for (int s=a.length-1;s>=0;s--)
		{
			for (int i=s ;i>=0;i--)
			{
				int sum=0;

				for (int j=s;j>=i;j--)
				{
					sum=sum+a[j];
				}
					if (sum==key)
					{
						c++;
					for (int j=s;j>=i;j--)
					{

						System.out.print(a[j]+" ");

					}
					System.out.println();
					}
			}
		}
		if (c==0)
		{
			System.out.println("-1");
		}
	}
}
*/

/*
//subarray sum in reverse
public class DSA {
    public static void main(String[] args) {
        int[] a = {-1,-2,-3,-4};
        int key = -7; // Desired sum

        // Iterate over each starting index of subarrays in reverse
        for (int s = a.length - 1; s >= 0; s--) {
            int sum = 0; // Initialize sum for the current subarray

            // Iterate over each ending index of subarrays in reverse
            for (int i = s; i >= 0; i--) {
                sum += a[i]; // Add current element to sum

                // Check if the current subarray sum equals key
                if (sum == key) {
                    // Print the subarray from i to s
                    for (int j = i; j <= s; j++) {
                        System.out.print(a[j] + " ");
                    }
                    System.out.println(); // New line after each subarray
                }
            }
        }
    }
}
*/

/*
//inverse b/w indices and values an array

public class DSA {
	public static void main(String[] args)
	{
		int a[] = {0,4,0,1,2,3};
		int[] b=new int[a.length];
		for (int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println();
		for (int i=0;i<a.length;i++)
		{
			int v=a[i];
			b[v]=i;
		}
		for (int i=0;i<b.length;i++)
		{
			System.out.print(b[i]+" ");
		}
		//a->2 3 1 0 4
		//b->3 2 0 1 4
	}
}

*/

/*
//frequency of elements in a sorted array
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {1,2,2,3,3,3,4};
		int f=1;
		int i=1;
		while(i<a.length)
		{
			while(i<a.length && a[i]==a[i-1])
			{
				f++;
				i++;
			}
			System.out.println(a[i-1]+"->"+f);
			i++;
			f=1;
		}
		if (a.length==1 || a[i-1]!=a[i-2])
		{
			System.out.println(a[i-1]+"->"+f);
		}
	}
}

*/

/*

//Leader in an array
//An element is leader if it is greater than all the elements to its right side.
//And the "rightmost element is always a leader"
public class DSA {
	static void findLeaders(int[] a)
	{
		int n=a.length;
		int curleader=a[n-1];
		System.out.print(a[n-1]+" ");
		for (int i=n-2;i>=0;i--)
		{
			if (a[i]>curleader)
			{
				curleader=a[i];
				System.out.print(curleader+" ");
			}
		}
	}
	public static void main(String[] args)
	{
		int[] a= {8,11,5,11,7,6,3};
		findLeaders(a);
	}
}
*/

/*
//Trapping rain water

public class DSA {
	static int trapWater(int[] a)
	{
		int res=0;
		for (int i=1;i<=a.length-2;i++)
		{
			int lb=a[i];
			for (int j=0;j<i;j++)
			{
				if (a[j]>lb)
				{
					lb=a[j];
				}
			}
			int rb=a[i];
			for (int j=i+1;j<a.length;j++)
			{
				if (a[j]>rb)
				{
					rb=a[j];
				}
			}
			int wl;
			if (rb<lb)
			{
				wl=rb;
			}
			else
			{
				wl=lb;
			}
			int tw=wl-a[i];
			res=res+tw;
		}
		return res;
	}
	public static void main(String[] args)
	{
		int[] a= {0,1,0,2,1,0,1,3,2,1,2,1};//-->6    ||{4,2,0,3,2,5}-->9
		System.out.println(trapWater(a));
	}
}
*/

/*
//3-10-2024.
//Trapping rain water in optimized in time complexity
public class DSA {
	static int trapWater(int[] a)
	{
		int res=0;
		int[] lb=new int[a.length];
		int[] rb=new int[a.length];
		lb[0]=a[0];
		for (int i=1;i<a.length;i++)
		{
			lb[i]=Math.max(a[i],lb[i-1]);
		}
//		for (int i=0;i<lb.length;i++)
//		{
//			System.out.print(lb[i]+" ");
//		}
//		System.out.println();
		rb[a.length-1]=a[a.length-1];
		for (int i=a.length-2;i>=0;i--)
		{
			rb[i]=Math.max(a[i],rb[i+1]);
		}
//		for (int i=0;i<rb.length;i++)
//		{
//			System.out.print(rb[i]+" ");
//		}
		for (int i=1;i<a.length-1;i++)
		{
			res=res+Math.min(lb[i],rb[i])-a[i];
		}
		return res;
	}
	public static void main(String[] args)
	{
		int[] a= {4,2,0,3,2,5};
		System.out.print(trapWater(a));
	}
}

*/

/*
//Trapping rain water in optimized in time complexity of O(n) & space complexity of O(1)
public class DSA {
	static int trapWater(int[] a)
	{
		int l=0;
		int r=a.length-1;
		int lhb=a[0];
		int rhb=a[a.length-1];
		int res=0;
		while(l<=r)
		{
			if (lhb<=rhb)
			{
				if (a[l]>=lhb)
				{
					lhb=a[l];
				}
				else
				{
					res=res+lhb-a[l];
				}
				l++;
			}
			else
			{
				if (a[r]>=rhb)
				{
					rhb=a[r];
				}
				else
				{
					res=res+rhb-a[r];
				}
				r--;
			}
		}
		return res;
	}
	public static void main(String[] args)
	{
		int[] a= {0,1,0,2,1,0,1,3,2,1,2,1};
		System.out.print(trapWater(a));
	}
}
*/

/*
//Consecutive one's navie approach
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {0,1,1,0,0,1,1,1,0};
		int mc=0;
		for (int i=0;i<a.length;i++)
		{
			int c=0;
			for (int j=i;j<a.length;j++)
			{
				if (a[j]==1)
				{
					c++;
				}
				else
				{
					break;
				}
			}
			mc=Math.max(mc, c);
		}
		System.out.println(mc);
	}
}

*/

/*
//Consecutive one's
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {0,1,1,0,0,1,1,1,0};
		int mc=0;
		int c=0;
		for (int i=0;i<a.length;i++)
		{
			if (a[i]==1)
			{
				c++;
			}
			else
			{
				c=0;
			}
			mc=Math.max(mc, c);
		}
		System.out.println(mc);
	}
}
*/

/*
//max sum of subArray
public class DSA {
	public static void main(String[] args)
	{
		int a[] = {-1,3,4,-2};
		int key=9;
		int m_sum=0;
		for (int i=0;i<a.length;i++)
		{
			int sum=0;
			for (int j=i;j<a.length;j++)
			{
				sum=sum+a[j];
				m_sum=Math.max(sum,m_sum);
			}
		}
		System.out.println(m_sum);
	}
}
*/

/*
//max sum of subArray optimized
public class DSA {
	public static void main(String[] args)
	{
		int a[] = {-2,1,-3,4,-1,2,1,-5,4};//6

		int m_sum=a[0];
		int sum=a[0];
		for (int i=1;i<a.length;i++)
		{
			if (sum>=0) {
			sum=sum+a[i];
			m_sum=Math.max(sum,m_sum);
			}
			else
			{
				sum=a[i];
			}
			m_sum=Math.max(sum,m_sum);
		}
		System.out.println(m_sum);
	}
}
*/

/*
//Wintlt company question on maxSum of subArray optimized & print maxSum sub array elements
public class DSA {
    public static void main(String[] args) {
        int[] a = {1,2,3,-2,5};
        int n = a.length;

        // Initializing variables
        int maxSum = a[0];
        int currentSum = a[0];
        int start = 0;  // Starting index of the max subarray
        int end = 0;    // Ending index of the max subarray
        int tempStart = 0;  // Temporary start index of the current subarray

        for (int i = 1; i < n; i++) {
            if (currentSum >= 0) {
                currentSum += a[i];
            } else {
                currentSum = a[i];
                tempStart = i;  // Update the start index of the current subarray
            }

            // Update the max sum and indices
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        // Print the maximum sum
        System.out.println("Maximum Sum: " + maxSum);

        // Print the subarray that produces the maximum sum
        System.out.print("Subarray with Maximum Sum: ");
        for (int i = start; i <= end; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

*/

/*
//Date:-4-9-2024
//Majority of the element
//if the element that appears more than half of the len of array(n/2) that is major element
public class DSA {
	public static void main(String[] args)
	{
		int a[] = {2,1,1,2,2,1,1};//
		for (int i=0;i<a.length;i++)
		{
			int c=1;
			for (int j=i+1;j<a.length;j++)
			{
				if (a[i]==a[j])
				{
					c++;
				}
			}
			if (c>a.length/2)
			{
				System.out.println(a[i]);
				break;
			}
		}
	}
}
*/

/*
//Majority of the element optimized
public class DSA {
	public static void main(String[] args)
	{
		int a[] = {2,1,1,2,2,2};//o/p=2
		int majEle=a[0];
		int c=1;
		int isMaj=0;
		for (int i=1;i<a.length;i++)
		{
			if (majEle==a[i])
			{
				c++;
			}
			else
			{
				c--;
			}
			if(c==0)
			{
				majEle=a[i];
				c=1;
			}
		}
//		for(int i=0;i<a.length;i++)
//		{
//			if (majEle==a[i])
//			{
//				isMaj++;
//			}
//		}
//		if(isMaj>a.length/2)
//		{
//			System.out.println(majEle);
//		}
//		else
//		{
//			System.out.println("-1");
//		}
  		System.out.println(majEle);
	}
}
*/

/*
//max sum of subArrray of k elements naive approach
public class DSA {
	public static void main(String[] args)
	{

		int[] a= {2,9,31,-4,21,7};
		int k=3;
		if (k>a.length)
		{
			System.out.println("invalid window length");
		}
		else {
		int maxSum=Integer.MIN_VALUE;
		for (int i = 0; i <=a.length-k; i++) {
			int sum=0;
			int c=0;
			for (int j = i; c < k; j++)
			{
				c++;
				sum+=a[j];
				System.out.printf("%02d ",a[j]);
			}
			System.out.println();
				maxSum=Math.max(maxSum, sum);

		}
		System.out.println("maxSum="+maxSum);
		}
	}
}
*/

/*
//max sum of subArrray of k elements optimized approach sliding window technique
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {2,9,31,-4,21,7};
		int k=3;
		int maxSum=Integer.MIN_VALUE;
		int winsum=0;
		for (int i=0;i<k;i++)
		{
			winsum+=a[i];
		}
		for(int i=k;i<a.length;i++)
		{
			winsum=winsum-a[i-k]+a[i];
			maxSum=Math.max(maxSum, winsum);
		}
		System.out.println(maxSum);
	}
}

*/

/*
//subarrays whose sum==k for a given length
public class DSA {
//	static void printSubarrays(int[] a,int st,int end)
//	{
//		for (int j = st; j <=end ; j++) {
//			System.out.print(a[j]+" ");
//		}
//		System.out.println();
//	}
	public static void main(String[] args)
	{
		int[] a= {5,1,2,4,9,3,1,3,3};
		int size=3;
		int k=15;
		int sum=0;
		for(int i=0;i<size;i++)
		{
			sum=sum+a[i];
		}
		if (sum==k)
		{
			for (int i = 0; i < size; i++) {
				System.out.print(a[i]+" ");
			}
			System.out.println();
		}
		for(int i=size;i<a.length;i++)
		{
			sum=sum+a[i]-a[i-size];
			if(sum==k)
			{
				//printSubarrays(a,i-size+1,i);
				for (int j = i-size +1; j <=i ; j++) {
					System.out.print(a[j]+" ");
				}
				System.out.println();
			}
		}

	}
}

*/

//public class DSA {
//	public static void main(String[] args)
//	{
//		int[] a= {1,2,3,4,5};
//		int k=3;
//		int i=0;
//		for (;i<k;i++)
//		{
//			System.out.print(a[i]+" ");
//		}
//		for (int j = i-k; j < a.length; j++) {
//
//			System.out.print(a[j]+" ");
//		}
//
//	}
//}

/*
//the smallest subarray with sum equal to k
public class DSA {
    public static void main(String[] args) {
        int[] arr = {10,2,4,8,7}; // Example array
        int k = 15; // Desired sum

        // Find and print the smallest subarray with sum equal to k
        Result result = findSmallestSubarrayWithSum(arr, k);

        if (result.length != Integer.MAX_VALUE) {
            System.out.println("Smallest subarray length: " + result.length);
            System.out.print("Subarray: ");
            for (int i = result.start; i <= result.end; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("No subarray with the given sum found.");
        }
    }

    public static Result findSmallestSubarrayWithSum(int[] arr, int k) {
        int start = 0, end = 0, currentSum = 0;
        int minLength = Integer.MAX_VALUE;
        int minStart = 0, minEnd = 0;

        while (end < arr.length) {
            // Expand the window by including arr[end]
            currentSum += arr[end];
            end++;

            // Contract the window if the currentSum is greater than or equal to k
            while (currentSum >= k) {
                if (currentSum == k) {
                    if (end - start < minLength) {
                        minLength = end - start;
                        minStart = start;
                        minEnd = end - 1;
                    }
                }
                currentSum -= arr[start];
                start++;
            }
        }

        return new Result(minLength, minStart, minEnd);
    }

    // Helper class to store the result
    static class Result {
        int length;
        int start;
        int end;

        Result(int length, int start, int end) {
            this.length = length;
            this.start = start;
            this.end = end;
        }
    }
}
*/

/*
//Minimum consecutive flips
public class DSA {
	public static void main(String[] args)
	{
		int[] a= {0,0,1,1,0,1};
		for (int i=1;i<a.length;i++)
		{
			if(a[i]!=a[i-1])
			{
				if(a[i]!=a[0])
				{
					System.out.print(i+"-");
				}
				else
				{
					System.out.println(i-1);
				}
			}
		}
		if(a[a.length-1]!=a[0])
		{
			System.out.print(a.length-1);
		}
	}
}
*/

/*

//merge sort algorithm

public class DSA {
	static void mergeSort(int[] a)
	{
		if(a.length<2)
		{
			return;
		}
		int m=a.length/2;
		int[] lh=new int[m];       // lh - > left half array  && rh - > right half array
		int[] rh=new int[a.length-m];
		for (int i = 0; i <m; i++) {
			lh[i]=a[i];
		}
		for (int i = m; i < a.length; i++) {
			rh[i-m]=a[i];
		}
		mergeSort(lh);
		mergeSort(rh);
		merge(a,lh,rh);
	}
	static void merge(int[] a,int[] lh,int[] rh)
	{
		int ls=lh.length,rs=rh.length;        // ls - > left half array size  && rs - > right half array size
		int li=0,ri=0,ai=0;                   //li - > left half array index && ri - > right half array index

		while(li<ls && ri<rs)
		{
			if(lh[li]<=rh[ri])
			{
				a[ai++]=lh[li++];
			}
			else
			{
				a[ai++]=rh[ri++];
			}
		}
		while(li<ls)
		{
			a[ai++]=lh[li++];
		}
		while(ri<rs)
		{
			a[ai++]=rh[ri++];
		}
	}
	public static void main(String[] args)
	{
		int[] a = {38, 27, 43, 3, 9, 82, 10};
        mergeSort(a);
        for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
	}
}

*/

/*
//Quick sort

public class DSA {
	static void quickSort(int[] a,int low,int high)
	{
		if(low<high) //if  low >= high, no sorting is needed.
		{
		int pi=partition(a,low,high);

		quickSort(a,low,pi-1);
		quickSort(a,pi+1,high);
		}
	}
	static int partition(int[] a,int low,int high)
	{
		int pivot=a[high]; //last element of an array
		int i=(low-1);   //smallest element index of an array
		for (int j = low; j <high ; j++)
		{
			if (a[j]<=pivot)
			{
				i++;
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
		int temp=a[i+1];
		a[i+1]=a[high];
		a[high]=temp;
	return i+1;
	}


public static void main(String[] args)
	{
		int[] a = {38, 27, 43, 3, 9, 82, 10};
        quickSort(a,0,a.length-1);
        for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
	}
}

*/

// <-------------------------------------------------------MATRICES-------------------------------------------------------->

/*
//8-10-2014
//matrix Zig-Zag
import java.util.Scanner;
public class DSA {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		int[][] matrix =new int[m][n];
		  for (int i = 0; i < matrix.length; i++) {
	            for (int j = 0; j < matrix[i].length; j++) {
	               matrix[i][j]=sc.nextInt();
	            }

	        }
		  for (int i = 0; i < matrix.length; i++) {
			  if (i%2==0) {
	            for (int j = 0; j < matrix[i].length; j++) {
	                System.out.print(matrix[i][j] + " ");
	            }
			  }

			  else {
		            for (int j = matrix[i].length-1; j>=0; j--) {
		                System.out.print(matrix[i][j] + " ");
		            }
			  }
			  System.out.println();
	             // Move to the next line after printing a row
	        }
	}
}

//3
//3
//input
//1 2 3
//4 5 6
//7 8 9
//ouput
//1 2 3
//6 5 4
//7 8 9

*/

/*
//matrix boundary
public class DSA {
	public static void main(String[] args)
	{
		int[][] a= {{1,2,3,4,5},{6,7,8,9,10},
				{11,12,13,14,15},{16,17,18,19,20},
				{21,22,23,24,25}};
		//output-1 2 3 4 5 10 15 20 25 24 23 22 21 16 11 6
		int i=0,j=0;
		for ( j=0;j<a.length;j++)
		{
			System.out.print(a[i][j]+" ");
		}
		j=a.length-1;
		for ( i=1;i<a.length;i++)
		{
			System.out.print(a[i][j]+" ");
		}
		i=a.length-1;
		for ( j=a.length-2;j>= 0;j--)
		{
			System.out.print(a[i][j]+" ");
		}
		j=0;
		for ( i=a.length-2;i>=1;i--)
		{
			System.out.print(a[i][j]+" ");
		}
	}
}
*/
/*
public class DSA {
	public static void main(String[] args)
	{
		int[][] a= {{1,2,3,4,5},{6,7,8,9,10},
				{11,12,13,14,15},{16,17,18,19,20},
				{21,22,23,24,25}};
		int target=5;
		for (int i=0;i<a.length;i++)
		{
			for (int j=0;j<a[i].length;j++)
			{

					System.out.printf("%02d ",a[i][j]);//to print leading zero if the length is 1,for space"%02d " after d give some space it prints

			}
			System.out.println();
		}
	}
}

*/

/*
//check if k is in the matrix or not || brute force approach O(m*n)
public class DSA {
	public static void main(String[] args)
	{
		int[][] a= {{1,2,3,4,5},{6,7,8,9,10},
				{11,12,13,14,15},{16,17,18,19,20},
				{21,22,23,24,25}};
		int target=5;
		for (int i=0;i<a.length;i++)
		{
			for (int j=0;j<a[i].length;j++)
			{
				if (target==a[i][j])
				{
					System.out.println(a[i][j]+" ");
				}
			}
		}
	}
}
*/

/*
//check if k is in the matrix or not || optimized approach O(m+n)
public class DSA {
	public static void main(String[] args)
	{
		int[][] a= {{1,2,3,4,5},{6,7,8,9,10},
				{11,12,13,14,15},{16,17,18,19,20},
				{21,22,23,24,25}};
		int target=25;
		boolean isPresnt=false;
		int i=0,j=a[i].length-1;
		while(i<a.length && j>=0)
		{
			if (target==a[i][j])
			{
				isPresnt=true;
				break;
			}
			else if(target<a[i][j])
			{
				j--;
			}
			else
			{
				i++;
			}
		}
		System.out.println(isPresnt);
	}
}
*/

/*
//find median in 2D matrix where all rows are sorted
public class DSA {
	static int binarySearch(int[] a,int k)
	{
		int l=0,h=a.length-1;
		while(l<=h)
		{
			int mid=(l+h)/2;
			if(a[mid]==k)
			{
				return mid;
			}
			else if(k<=a[mid])
			{
				h=mid-1;
			}
			else
			{
				l=mid+1;
			}
		}
		return -l;
	}
	static int findMedian(int[][] matrix)
	{
		int min=matrix[0][0],max=matrix[0][0];
		int medianPos=(matrix.length*matrix[1].length+1)/2;

		for (int i = 0; i < matrix.length; i++)
		{
			if(matrix[i][0]<min)
			{
				min=matrix[i][0];
			}
			if(matrix[i][matrix[0].length-1]>max)
			{
				max=matrix[i][matrix[0].length-1];
			}
		}
		while(min<max)
		{
			int mid=(min+max)/2;
			int c=0;
			for (int i=0;i<matrix.length;i++)
			{
				int x=binarySearch(matrix[i],mid);
				if(x>=0)
				{
					while(matrix[i][x]==mid )
					{
						x++;
					}
				}
				else
				{
					x=-x;
				}
				c=c+x;//c+=x;

			}
			if(c<medianPos)
			{
				min=mid+1;
			}
			else
			{
				max=mid;
			}
		}
		return min;
	}
	public static void main(String[] args)
	{
		int[][] matrix= {{5,11,20,35,45},
				           {1,2,3,5,6},
				           {13,14,16,19,21}};
		System.out.println(findMedian(matrix));
	}
}
*/

/*
 //chatgpt
public class DSA {
    // Binary search to count elements less than or equal to k in a row
    static int countLessEqual(int[] a, int k) {
        int l = 0, h = a.length - 1;
        while (l <= h) {
            int mid = (l + h) / 2;
            if (a[mid] <= k) {
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return l; // l is the count of elements <= k
    }

    // Function to find the median of a sorted matrix
    static int findMedian(int[][] matrix) {
        int min = matrix[0][0];
        int max = matrix[0][0];
        int rows = matrix.length;
        int cols = matrix[0].length;
        int medianPos = (rows * cols + 1) / 2;

        // Finding the min and max values in the matrix
        for (int i = 0; i < rows; i++) {
            if (matrix[i][0] < min) {
                min = matrix[i][0];
            }
            if (matrix[i][cols - 1] > max) {
                max = matrix[i][cols - 1];
            }
        }

        // Binary search to find the median
        while (min < max) {
            int mid = (min + max) / 2;
            int count = 0;

            // Count elements less than or equal to mid
            for (int i = 0; i < rows; i++) {
                count += countLessEqual(matrix[i], mid);
            }

            // Adjust search range based on count
            if (count < medianPos) {
                min = mid + 1;
            } else {
                max = mid;
            }
        }

        return min;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {5, 11, 20, 35, 45},
            {1, 2, 3, 4, 6},
            {13, 14, 16, 19, 21}
        };
        System.out.println(findMedian(matrix));
    }
}

*/

/*
//spiral Matrix
import java.util.ArrayList;
import java.util.List;
public class DSA {
	static List<Integer> spiralMatrix(int[][] a)
	{
		ArrayList<Integer> res=new ArrayList<Integer>();
		int top=0,bottom=a.length-1;
		int left=0,right=a[0].length-1;
		while(top<=bottom && left<=right)
		{
			for (int i=left;i<=right;i++)
			{
				res.add(a[top][i]);
			}
			top++;
			for (int i=top;i<=bottom;i++)
			{
				res.add(a[i][right]);
			}
			right--;
			if(!(top<=bottom && left<=right))
			{
				break;
			}
			for (int i=right;i>=left;i--)
			{
				res.add(a[bottom][i]);
			}
			bottom--;
			for (int i=bottom;i>=top;i--)
			{
				res.add(a[i][left]);
			}
			left++;
		}
		return res;
	}
	static void print(int[][] a)
	{
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.printf("%02d ",a[i][j]);
			}
			System.out.println();
		}
	}

    public static void main(String[] args) {
        int[][] a = {
            {5, 11, 20, 35, 45},
            {1, 2, 3, 4, 6},
            {13, 14, 16, 19, 21},
            {4, 11, 20, 35, 45},
            {5, 11, 20, 35, 5}};
      //[5, 11, 20, 35, 45, 6, 21, 45, 5, 35, 20, 11, 5, 4, 13, 1, 2, 3, 4, 19, 35, 20, 11, 14, 16]
      //[5, 11, 20, 35, 45, 6, 21, 45, 5, 35, 20, 11, 5, 4, 13, 1, 2, 3, 4, 19, 35, 20, 11, 14, 16]

        print(a);
        System.out.println();
        List<Integer> spiralmatrix=spiralMatrix(a);
        System.out.println(spiralmatrix);
    }
}


*/

/*
//Transpose of  Matrix
public class DSA {
	//Navie or brute approach
	static int[][] transpose(int[][] a)
	{
		int[][] res=new int[a.length][a.length];
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				res[j][i]=a[i][j];
			}
		}
		return res;
	}
	//optimized approach
	static void transpose2(int[][] a)
	{
		for (int i = 0; i < a.length-1; i++) {
			for (int j = i+1; j < a.length; j++) {
				int temp=a[i][j];
				a[i][j]=a[j][i];
				a[j][i]=temp;
			}
		}
	}
	static void print(int[][] a)
	{
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.printf("%02d ",a[i][j]);
			}
			System.out.println();
		}
	}
    public static void main(String[] args) {
        int[][] a = {
            {5, 11, 20, 35, 45},
            {1, 2, 3, 4, 6},
            {13, 14, 16, 19, 21},
            {5, 11, 20, 35, 45},
            {5, 11, 20, 35, 45}};
        int res[][]= transpose(a);
        print(a);//input
        System.out.println();
        print(res);
        System.out.println();
        transpose2(a);
        print(a);
    }
}

*/

/*
//mirror matrix (reverse the columns of the matrix)//right to left
public class DSA {

	static void print(int[][] a)
	{
		for (int i = 0; i<a.length ; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.printf("%02d ",a[i][j]);
			}
			System.out.println();
		}
	}

	//brute force (or) naive approach (space complexity is O(1) & time complexity is O(n^2)
	static void mirrorMatrix1(int[][] a)
	{
		for (int i = 0; i<a.length ; i++) {
			for (int j = a[i].length-1; j >=0 ; j--) {
				System.out.printf("%02d ",a[i][j]);
			}
			System.out.println();
		}
	}

	//optimized approach (right to left) t.c is O(n)
	static void mirrorMatrix2(int[][] a)
	{
		for (int i = 0; i < a.length; i++) {
			int left=0,right=a[i].length-1;
			while(left<right)
			{
				int temp=a[i][left];
				a[i][left]=a[i][right];
				a[i][right]=temp;
				left++;
				right--;
			}
		}
	}


		//brute force (or) naive approach bottom to top mirror (space complexity is O()
		static void mirrorMatrix3(int[][] a)
		{
			for (int i = a.length-1; i>=0 ; i--) {
				for (int j = 0; j < a[i].length; j++) {
					System.out.printf("%02d ",a[i][j]);
				}
				System.out.println();
			}
		}

		//optimized approach bottom to top mirror
	 	static void mirrorMatrix4(int[][] a)
	 	{
	 	int numRows = a.length;
	    for (int i = 0; i < numRows / 2; i++)
	    {
	        int[] temp = a[i];
	        a[i] = a[numRows - 1 - i];
	        a[numRows - 1 - i] = temp;
	    }
	 	}

    public static void main(String[] args) {
//        int[][] a = {
//            {1,2,3,4,5},
//            {6,7,8,9,10},
//            {11, 12, 13, 14, 15},
//            {16,17,18,19,20},
//            {21,22,23,24,25}};
    	int[][] a= {{1,6,11,16,21},
    			{2,7,12,17,22},
    			{3,8,13,18,23},
    			{4,9,14,19,24},
    			{5,10,15,20,25}};

        print(a);
        System.out.println();
        //mirrorMatrix1(a);
        System.out.println();
        mirrorMatrix2(a);//left to right
        print(a);
//        System.out.println();
      //  mirrorMatrix3(a);//bottom to top mirror




    }
}

*/

/*
//rotate image 90 degrees clock wise
//step 1.traverse matrix form bottom to top mirror
//step 2.then transpose the resultant
public class DSA {

	static void print(int[][] a)
	{
		for (int i = 0; i<a.length ; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.printf("%02d ",a[i][j]);
			}
			System.out.println();
		}
	}
	//brute force (or) naive approach bottom to top mirror (space complexity is O()
//	static int[][] mirrorMatrix3(int[][] a) {
//        int[][] res = new int[a.length][a[0].length];
//        for (int i = 0; i < a.length; i++) {
//            for (int j = 0; j < a[i].length; j++) {
//                res[i][j] = a[a.length - 1 - i][j];
//            }
//        }
//        return res;
//    }

	//optimized approach bottom to top mirror
 	static void mirrorMatrix3(int[][] a)
 	{
 	int numRows = a.length;
    for (int i = 0; i < numRows / 2; i++)
    {
        int[] temp = a[i];
        a[i] = a[numRows - 1 - i];
        a[numRows - 1 - i] = temp;
    }
	}

		static void transposeMirror(int[][] a)
		{
			for (int i = 0; i < a.length-1; i++) {
				for (int j = i+1; j < a.length; j++) {
					int temp=a[i][j];
					a[i][j]=a[j][i];
					a[j][i]=temp;
				}
			}
		}

    public static void main(String[] args) {
//        int[][] a = {
//            {1,2,3,4,5},
//            {6,7,8,9,10},
//            {11, 12, 13, 14, 15},
//            {16,17,18,19,20},
//            {21,22,23,24,25}};
    	int[][] a= {{1,6,11,16,21},
    			{2,7,12,17,22},
    			{3,8,13,18,23},
    			{4,9,14,19,24},
    			{5,10,15,20,25}};

    	mirrorMatrix3(a);
    	transposeMirror(a);
    	print(a);

//        System.out.println("original");
//        print(a);
//        System.out.println();
//        //bottom to top mirror
//        System.out.println("mirror");
//        int[][] res = mirrorMatrix3(a);
//        print(res);
//        System.out.println();
//        System.out.println("transpose");
//		transposeMirror(res);
//		print(res);
    }
}

*/

/*
//rotate matrix 90 degrees clock wise
//step 1.transpose the resultant
//step 2.traverse matrix form right to left
public class DSA {

	static void print(int[][] a)
	{
		for (int i = 0; i<a.length ; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.printf("%02d ",a[i][j]);
			}
			System.out.println();
		}
	}

		static void transpose(int[][] a)
		{
			for (int i = 0; i < a.length-1; i++) {
				for (int j = i+1; j < a.length; j++) {
					int temp=a[i][j];
					a[i][j]=a[j][i];
					a[j][i]=temp;
				}
			}
		}
		static void mirrorMatrix(int[][] a)//right to left
		{
			for (int i = 0; i < a.length; i++) {
				int left=0,right=a[i].length-1;
				while(left<right)
				{
					int temp=a[i][left];
					a[i][left]=a[i][right];
					a[i][right]=temp;
					left++;
					right--;
				}
			}
		}
		static void rotateMatrix(int[][] a)
		{
			transpose(a);
	    	mirrorMatrix(a);//right to left
	    	print(a);
		}
    public static void main(String[] args) {
//        int[][] a = {
//            {1,2,3,4,5},
//            {6,7,8,9,10},
//            {11, 12, 13, 14, 15},
//            {16,17,18,19,20},
//            {21,22,23,24,25}};
    	int[][] a= {{1,6,11,16,21},
    			{2,7,12,17,22},
    			{3,8,13,18,23},
    			{4,9,14,19,24},
    			{5,10,15,20,25}};

    	rotateMatrix(a);
    }
}

*/

//<------------------------------------------Linked List---------------------------------------------------->

/*

//13-9-2024

//Basic
//Traversal of LinkedList

class Node{
	int data;
	Node next;
	Node(int data)
	{
		this.data=data;
		this.next=null;
	}
}


public class DSA {

	static void printLinkedList(Node head)
	{

		Node curr=head;
		while (curr!=null) {
			System.out.println(curr.data);
			curr=curr.next;
		}
	}

    public static void main(String[] args) {
    	LinkedList ll=new LinkedList();
    	Node p1 =new Node(10);
    	Node p2 =new Node(20);
    	Node p3 =new Node(30);
    	Node p4 =new Node(40);

    	p1.next=p2;
    	p2.next=p3;
    	p3.next=p4;
    	Node head =p1;
    	printLinkedList(head);
    }
}



*/

/*

//Linked->List Practice

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
class LinkedList
{
	Node head;
	void print()
	{
		Node cur=head;
		while(cur!=null)
		{
			System.out.print(cur.data+" ");
			cur=cur.next;
		}
	}
	void add(int e)
	{
		Node temp=new Node(e);
		if(head==null)
		{
			head=temp;
		}
		else
		{
			Node cur=head;
			while(cur.next!=null)
			{
				cur=cur.next;
			}
			cur.next=temp;
		}
	}
	void addFirst(int e)
	{
		Node temp=new Node(e);
		if(head==null) {
			head=temp;
		}
		else {
			temp.next=head;
			head=temp;
		}
	}
	void add(int idx,int e) throws ArrayIndexOutOfBoundsException
	{
		try {
			Node temp=new Node(e);
			if(idx==0)
			{
				addFirst(e);
				//head=temp gives - > the method sets head to temp, which effectively makes the new node the new head of the list. This causes the list to lose its previous nodes.
			}
			else
			{
				Node cur=head;
				int c=0;
				while(c<idx-1)
				{
					cur=cur.next;
				}
				temp.next=cur.next;
				cur.next=temp;
			}
		} catch (NullPointerException e1) {
		      throw new IndexOutOfBoundsException();
		}

	}

	void addAll(int[] elements)
	{
		for( int element :elements )
		{
			add(element);
		}
	}

}


public class DSA {

    public static void main(String[] args) {
//    	Node n1= new Node(19);  //for just node class persent
//    	System.out.println(n1.data);
//    	LinkedList ll=new LinkedList();


//    	Node n1= new Node(19);      //class Node & class LinkedList with only print method
//    	LinkedList ll=new LinkedList();
//    	ll.head=n1;
//    	ll.print();

//    	LinkedList ll=new LinkedList();
//    	ll.add(10);////class Node & class LinkedList with only print method & add method
//    	ll.add(20);
//
//    	ll.print();

    	LinkedList ll=new LinkedList();
    	ll.addFirst(15);
//    	ll.addFirst(16);
    	ll.add(4,13);
//    	int[] ar= {1,2,3,4,5,6};
//
//    	ll.addAll(ar);
    	ll.print();

    }
}

*/

/*
//To add a linkedList element

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
class LinkedList
{
	Node head;

	void print()
	{
		Node cur=head;
		while(cur!=null)
		{
			System.out.print(cur.data+" ");
			cur=cur.next;
		}
		System.out.println();
	}

	void add(int data)
	{
		Node temp=new Node(data);
		if(head==null) {
			head=temp;
		}
		else {
			Node cur=head;
			while (cur.next!=null) {
				cur=cur.next;
			}
			cur.next=temp;
		}
	}

	void addFirst(int e)
	{
		Node temp=new Node(e);
		if(head==null)
		{
			head=temp;
		}
		else {
			temp.next=head;
			head=temp;
		}
	}

	void add(int idx,int ele) throws ArrayIndexOutOfBoundsException
	{
		try {
			if(idx==0)
			{
				addFirst(ele);
			}
			else {
				Node temp=new Node(ele);
				int c=0;
				Node cur=head;
				while(c<idx-1)
				{
					cur=cur.next;
					c++;
				}
				temp.next=cur.next;
				cur.next=temp;
			}

		} catch (NullPointerException e) {
			throw new IndexOutOfBoundsException();
		}

	}

	void addAll(int[] elements)
	{
		for( int element :elements )
		{
			add(element);
		}
	}

	void removeFirst()
	{
		if(head==null) {
			System.out.println("No elements in the Linked List");
		}
		else if(head.next==null) {
			head=null;
		}
		else if(head.next!=null){
			Node cur=head;
			head=cur.next;
			cur.next=null;
		}
	}
	void removeLast() {
		if(head==null) {
			System.out.println("No elements in the Linked List");
		}
		else if(head.next==null) {
			head=null;
		}
		else if(head.next!=null)
		{
			Node cur=head;
			while(cur.next.next!=null)
			{
				cur=cur.next;
			}
			cur.next=null;
		}
	}

	void indexOf(int value) {
		Node cur=head;
		int c=0;
		if(cur==null)
		{
			System.out.println("No elements ");
			return;
		}
		else
		{
			while(cur!=null) {
				if(cur.data==value)
				{
					System.out.println("index of "+value+ " is " +c);
					return;
				}
				cur=cur.next;
				c++;

				}
		}

		System.out.println(-1);
	}

	void lastIndexOf(int element) {
		Node cur=head;
		int c=0;
		int index=-1;
		while(cur!=null)
		{
			if(cur.data==element){
				index=c;
			}
			cur=cur.next;
			c++;
		}
		System.out.println("lastIndexOf "+ element+" is " +index);
	}

	void sizeOfList() {
		Node cur=head;
		int c=0;
		if(cur==null)
		{
			System.out.println("No elements ");
		}
		else
		{
			while(cur!=null) {
				cur=cur.next;
				c++;
				}
			System.out.print("length of LinkedList is "+c );
		}
	}
}

public class DSA {

    public static void main(String[] args) {
    	LinkedList ll = new LinkedList();

    	ll.add(10);
    	ll.add(20);
    	ll.add(30);
    	ll.add(40);
    	ll.add(10);

//    	ll.add(1,46);
//    	ll.addFirst(20);//To add a element linkedList at first position
//    	ll.addFirst(100);

//    	int[] ar= {1,2,3,4,5,6};
//
//    	ll.addAll(ar);
//    	ll.removeFirst();

//    	ll.print();
//
//    	ll.removeLast();
    	ll.print();
    	ll.indexOf(10);
    	ll.lastIndexOf(10);
    	ll.sizeOfList();



    }
}


*/

/*

//Final practice of  Linked-List class

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}

}

class LinkedList{
	Node head;

	void print() {
		Node cur=head;
		System.out.print("list is : ");
		while(cur !=null) {
			System.out.print(cur.data+" -> ");
			cur=cur.next;
		}
		System.out.println("null");
	}

	void addFirst(int element) {
		Node temp=new Node(element);
		if(head==null) {
			head=temp;
			return;
		}
		temp.next=head;
		head=temp;


	}
	void add (int element) {
		Node temp=new Node(element);
		if(head==null) {
			head=temp;
			return;
		}
		Node cur=head;
		while(cur.next!=null) {
			cur=cur.next;
		}
		cur.next=temp;
	}

	void removeFirst(){
		if(head==null) {
			System.out.print("no element ");
			return;
		}
		if(head.next==null) {
			head=null;
			System.out.println("null");
			return;
		}
		head=head.next;
//		Node cur=head;
//		head=cur.next;
//		cur.next=null;
	}

	void  remove() {
		if(head==null) {
			System.out.print("no element ");
			return;
		}
		if(head.next==null) {
			head=null;
			System.out.println("null");
			return;
		}
		Node cur=head;
		while(cur.next.next!=null) {
			cur=cur.next;
		}
		cur.next=null;
	}

	void addIndexOf(int idx,int element) {
		Node temp=new Node(element);
		if(idx==0) {
			addFirst(element);
			return;
		}
		int c=0;
		Node cur=head;
		while(c<idx-1) {
			cur=cur.next;
			c++;
		}
		temp.next=cur.next;
		cur.next=temp;

	}

	void addAll(int[] a) {
		for(int i=0;i<a.length;i++ ) {
			add(a[i]);
		}
	}

	void size() {
		Node cur=head;
		if(cur==null)
		{
			System.out.println("No elements ");
			return;
		}

		int c=0;

		while(cur!=null) {
			cur=cur.next;
			c++;
		}
		System.out.println("size of the list "+c);
	}

	void indexOf(int value) {
		Node cur=head;
		int c=0;
		if(cur==null) {
			System.out.println("No elements");
			return;
		}
		while(cur!=null) {
			if(cur.data==value) {
				System.out.println("Index of "+value+" is "+c);
				return;
			}
		c++;
		cur=cur.next;
		}
		System.out.println("-1");
	}

	void LastIndexOf(int value) {
		Node cur=head;
		int c=0;
		int index=-1;
		if(cur==null) {
			System.out.println("No elements");
		}
		while(cur!=null) {
			if(cur.data==value) {
				index=c;
			}
		c++;
		cur=cur.next;
		}
		System.out.println("Last index of "+value+" is "+index);
	}

	void reverse() {
		if(head== null || head.next==null) {
			return;
		}
		Node prevNode=null;
		Node curNode=head;
		while(curNode!=null) {
			Node nextNode=curNode.next;
			curNode.next=prevNode;
			prevNode=curNode;
			curNode=nextNode;

		}
		head.next=null;
		head=prevNode;
	}
}

public class DSA {

    public static void main(String[] args) {
    	LinkedList ll =new LinkedList();
    	ll.add(19);
    	ll.add(20);
    	ll.add(21);
    	ll.addIndexOf(3, 23);
    	ll.print();


//    	int[] a= {22,23,23,24,25,26};
//    	ll.addAll(a);
//    	ll.removeFirst();


//    	ll.indexOf(23);
//    	ll.LastIndexOf(23);
////    	ll.size();
//    	ll.print();
//    	ll.reverse();
//    	ll.print();
    	System.out.println();
    }
}

*/

/*

//add element in sorted LinkedList at a correct place in sorted list
class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class LinkedList{
	Node head;

	void print() {
		Node cur=head;
		while(cur!=null) {
			System.out.print(cur.data+" - > ");
			cur=cur.next;
		}
		System.out.println("null");
	}

	void add(int element) {
		Node temp=new Node(element);
		if(head==null) {
			head=temp;
		}
		else {
			Node cur=head;
			while(cur.next!=null) {
				cur=cur.next;
			}
			cur.next=temp;
		}
	}

	void addInSorted(int element) {
		Node temp = new Node(element);
		if(head==null) {
			head=temp;
		}
		else if(temp.data<head.data) {
			temp.next=head;
			head=temp;
		}

		else {
			Node cur=head;
			while(cur.next!=null && cur.next.data<temp.data) {
				cur=cur.next;
			}
			temp.next=cur.next;
			cur.next=temp;
		}
	}
}

public class DSA {

    public static void main(String[] args) {
    	LinkedList ll=new LinkedList();
    	ll.add(10);
    	ll.add(20);
    	ll.add(30);
    	ll.add(40);
    	ll.add(50);
    	ll.addInSorted(55);
    	ll.print();
    }
}

*/

/*

//Double-LinkedList

class Node{
	int data;
	Node next;
	Node previous;
	Node(int data){
		this.data=data;
		this.next=null;
		this.previous=null;
	}
}

class doubleLinkedList{
	Node head;
	Node tail;

	void add(int element) {
		Node temp = new Node(element);
		if(head==null) {
			head=temp;
			tail=temp;
		}
		else {
			tail.next=temp;
			temp.previous=tail;
			tail=temp;
		}
	}

	void print() {
		Node cur=head;
		System.out.print("list is : ");
		while(cur !=null) {
			System.out.print(cur.data+" -> ");
			cur=cur.next;
		}
		System.out.println("null");
	}
	void printReverse() {
		Node cur=tail;
		System.out.print("reverse list is : ");
		while(cur !=null) {
			System.out.print(cur.data+" -> ");
			cur=cur.previous;
		}
		System.out.println("null");
	}

	void addFirst(int element) {
		Node temp = new Node(element);
		if (head==null) {
			head=temp;
			tail=temp;
		}
		else {
			temp.next=head;
			head.previous=temp;
			head=temp;
		}
	}

	void add(int idx,int element) {
		Node temp = new Node(element);
		int c=0;
		Node cur=head;
		while(c<idx-1) {
			cur=cur.next;
			c++;
		}
		cur.next.previous=temp;
		temp.next=cur.next;
		cur.next=temp;
		temp.previous=cur;
	}

	void addAll(int[] elements) {

		for(int element:elements) {
			add(element);
		}
	}

	void removeFirst() {
		if(head==null) {

		}
		else if(head.next==null){
			head=null;
			tail=null;
		}
		else {
			Node cur=head;
			head=cur.next;//head=head.next;
			cur.next=null;
			head.previous=null;
		}
	}

	void removeLast() {
		if(head==null) {

		}
		else if(head.next==null){
			head=null;
			tail=null;
		}
		else {
			Node cur=head;
			cur=tail;
			tail=tail.previous;
			cur.previous=null;
			tail.next=null;

		}


	}

	void removeLastBurteApproach() {
		if(head==null) {

		}
		else if(head.next==null){
			head=null;
			tail=null;
		}
		else {
			Node cur=head;
			while(cur.next.next!=null) {
				cur=cur.next;
			}
			cur.next.previous=null;
			cur.next=null;

		}

	}

}


public class DSA {

    public static void main(String[] args) {
    	doubleLinkedList dll=new doubleLinkedList();
//    	dll.addFirst(5);
    	dll.add(10);
    	dll.add(20);
    	dll.add(30);
    	dll.add(40);
    	dll.add(2,25);

    	int[] a= {50,60,70,80,90};

    	dll.addAll(a);
    	dll.print();
    	dll.removeFirst();
    	dll.removeLastBurteApproach();
    	//dll.removeLast();
    	dll.print();
    	//dll.printReverse();
    }
}

*/

/*
//Circular LinkedList

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class CircularLinkedList{
	Node head;

	void print() {
		if(head==null) {
			return;
		}
		Node cur=head;
		do {
			System.out.print(cur.data+" ");
			cur=cur.next;
		}
		while(cur!=head);
		System.out.println();
	}

	void addFirst(int ele) {
		Node temp=new Node(ele);
		if(head==null) {
			head=temp;
			head.next=temp;
			return;
		}
//		Node cur=head.next;

		temp.next=head.next; //add at 0th & 1st element then swap the values
		head.next=temp;

		int swap=temp.data;
		temp.data=head.data;
		head.data=swap;

//		while(cur.next!=head) {
//			cur=cur.next;
//		}
//		cur.next=temp;
//		temp.next=head;
//		head=temp;
	}


	void addLast(int element) {
		Node temp=new Node(element);
		if (head==null) {
			head=temp;
			head.next=temp;
		}
		else
		{
			temp.next=head.next;
			head.next=temp;

			int swap=temp.data;
			temp.data=head.data;
			head.data=swap;

			head=head.next;
		}
//		else {
//			Node cur=head.next;
//			while(cur.next!=head) {
//				cur=cur.next;
//			}
//			cur.next=temp;
//			temp.next=head;
//		}
	}


	void removeFirst() {
		if(head==null) {

		}
		else if(head.next==head) {
			head=null;
		}
		else {

			int swap=head.next.data;
			head.next.data=head.data;
			head.data=swap;

			head.next=head.next.next;
		}


//		else if(head.next!=head){
//			Node cur=head.next;
//			while(cur.next != head) {
//				cur=cur.next;
//			}
//			cur.next=head.next;
//			head=head.next;
//		}
	}

	void removeLast() {
		if(head==null) {

		}
		else if(head==head.next) {
			head=null;
		}
		else {
			Node cur=head.next;
			while(cur.next.next!=head) {
				cur=cur.next;
			}
			cur.next=head;
		}
	}

}

public class DSA {

    public static void main(String[] args) {
    	CircularLinkedList cll = new CircularLinkedList();
    	cll.addLast(10);
    	cll.addLast(20);
    	cll.addLast(30);
    	cll.addLast(40);
    	cll.print();
    	cll.removeFirst();
    	cll.print();
    	cll.removeLast();
    	cll.print();

    }
}



*/

//------------------------------------------------Stack-----------------------------

/*

//Stack using ArrayList


import java.util.ArrayList;

//custom exception for stack under flow
class StackUnderFloWException extends Exception{
	public StackUnderFloWException() {
		super("No elements in satck");
	}
}
class stack{
	ArrayList<Integer> al;
	int top;
	stack(){
		this.al=new ArrayList<Integer>();
		this.top=-1;
	}
	void push(int ele) {
		this.al.add(ele);
		top++;//top variable increamented in add method
	}
	int pop() throws StackUnderFloWException {//exception handled orthrow back to method  it calls
		if(this.al.size()==0) {
			throw new StackUnderFloWException(); //creating object to StackUnderFloWException class
		}
		int idx=top--;
		int temp=(Integer)al.get(idx);//object(Wrapper class) type to integer(primitive) type conversion ->unboxing
		this.al.remove(idx);
		return temp;
	}

}

public class DSA {

    public static void main(String[] args) throws StackUnderFloWException {//we can try-catch block in stead this
    	stack s = new stack();
    	s.push(10);
    	s.push(20);
    	s.push(30);
    	System.out.println(s.al);
    	System.out.println(s.pop());
    	System.out.println(s.pop());
    	System.out.println(s.pop());


    }
}

*/

/*

//Stack using Array

class StackUnderFlowException extends Exception{
	StackUnderFlowException(){
		super("Stack under Flow Exception:cannot push elements");
	}
}


class stack{
	int [] arr;
	int top;
	int capacity;
	int size;
	stack(int capacity){
		this.arr=new int [capacity];
		this.top =-1;
		this.capacity = capacity;
		int size=0;
	}

	void push(int element) throws Exception { //add element at last
		if(top==capacity-1) {
			throw new Exception("Stack Overflow: Cannot push onto a full stack");
		}
		arr[++top]=element;
		size++;
	}

	int  pop() throws StackUnderFlowException{ //remove last element
		if(top==-1) {
			throw new StackUnderFlowException();
		}
		size--;
		return arr[top--];
	}

	int size() {
		return size;
	}

}
public class DSA {

    public static void main(String[] args) throws Exception {
    	stack mystack = new stack(3);//array capacity

    	mystack.push(10);
    	mystack.push(20);
    	mystack.push(30);
    	//mystack.push(40);


//    	mystack.push(20);

    	System.out.println(mystack.size());
    	System.out.println(mystack.pop());
    	System.out.println(mystack.pop());
    	System.out.println(mystack.pop());
    }
}


*/

/*


//Stack using LinkedList
class StackOverFlowException extends Exception{
	StackOverFlowException(){
		super("No elements  in stack to pop ");
	}
}
class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
class Stack{
	Node top;
	int size;

	Stack(){
		this.top=null;
		this.size=0;
	}

	void push(int ele) {//add first element
		Node temp=new Node(ele);
		temp.next=top;
		top=temp;
		size++;
	}

	int pop() throws StackOverFlowException{//remove first element
		if(top==null) {
			throw new StackOverFlowException();
		}
		int ele=top.data;
		top=top.next;
		size--;
		return ele;
	}

	int size() {
		return size;
	}

	int peek() {
		return top.data;
	}

	boolean isEmpty() {
		return top==null;

	}
}


class DSA{
	public static void main(String[] args) throws Exception {
		Stack s = new Stack();
		//System.out.println(s.isEmpty());
		s.push(10);
//		s.push(20);
//		s.push(30);
//		s.push(40);
		System.out.println(s.pop());

	}
}

*/

/*

//Linked-List->Stack & Balanced Parenthesis

import java.util.Scanner;
class StackOverFlowException extends Exception{
	StackOverFlowException(){
		super("No elements  in stack to pop ");
	}
}
class Node{
	char data;
	Node next;
	Node(char data){
		this.data=data;
		this.next=null;
	}
}
class CharStack{
	Node top;
	int size;

	CharStack(){
		this.top=null;
		this.size=0;
	}

	void push(char ele) {
		Node temp=new Node(ele);
		temp.next=top;
		top=temp;
		size++;
	}

	char pop() throws StackOverFlowException{
		if(top==null) {
			throw new StackOverFlowException();
		}
		char ele=top.data;
		top=top.next;
		size--;
		return ele;
	}

	int size() {
		return size;
	}

	char peek() {
		return top.data;
	}

	boolean isEmpty() {
		return top==null;

	}


	boolean isBalancedParenthesis(String s) throws StackOverFlowException {
		CharStack myStack =new CharStack();
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if(ch=='(' || ch=='{' || ch=='[') {
				myStack.push(ch);
			}
			else if(myStack.size()>0 && ch==')' && myStack.peek()=='(' ||
					 ch==']' && myStack.peek()=='[' ||
					 ch=='}' && myStack.peek()=='{'){
				myStack.pop();
			}
			else {
				return false;
			}
		}
		if(myStack.size()==0) {
			return true;
		}
		else {
			return false;
		}
	}
}


class DSA{
	public static void main(String[] args) throws Exception {
		Scanner scan = new Scanner(System.in);
		String s=scan.next();
		CharStack myStack = new CharStack();

		System.out.println(myStack.isBalancedParenthesis(s));


	}
}


*/

/*
//Closest smallest

public class Testprograms
{
    public static void main(String[] args)
    {
    	int[] a= {5,7,3,12,9};
//    	a[0]=-1;

    	for (int i = 0; i < a.length; i++) {
    		int x=-1;
			for (int j = i-1; j >=0 ; j--) {
				if(a[j]<a[i]) {
					x=a[j];
					break;
				}
			}
			System.out.print(x+" ");
		}
    }
}

*/

/*
//Stock Span
public class Testprograms
{
    public static void main(String[] args)
    {
    	int[] a= {12,14,10,15,6,10};
//    	a[0]=-1;

    	for (int i = 0; i < a.length; i++) {
    		int x=1;
			for (int j = i-1; j >=0 ; j--) {
				if(a[j]<a[i]) {
					x++;
				}

			}
			System.out.print(x+" ");
		}
    }
}


*/

/*
//closest smallest element towards left of the array
//i/p=5,7,3,12,9 o/p=-1,5,-1,3,3
import MyPackage.MyStackIntPackage;

class DSA{
	static void leftCloseSmallestEle(int[] a) throws Exception {
		MyStackIntPackage stack=new MyStackIntPackage();
		for(int i=0;i<a.length;i++) {
			while(stack.top!=null && stack.peek()>a[i]) {
				stack.pop();
			}
			if(stack.top==null) {
				System.out.print("-1"+" ");
			}
			else {
				System.out.print(stack.peek()+" ");
			}
			stack.push(a[i]);
		}
	}
	public static void main(String[] args)  throws Exception  {
		int[] a= {5,7,3,12,9};
		System.out.println("Original Array ");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
		System.out.println("Replacing elements with there closest elements");
		leftCloseSmallestEle(a);
	}
}

*/

/*
//Stock span
//i/p=12,14,10,15,6,10  o/p=1,2,1,4,1,2
import MyPackage.MyStackIntPackage;


class DSA{

	static void findStockSpanOfArray(int[] a) throws Exception {
		MyStackIntPackage stack = new MyStackIntPackage();
		for(int i=0;i<a.length;i++) {
			while(stack.size()>0 && a[stack.peek()]<a[i]) {
				stack.pop();
			}
			if(stack.top==null) {
				System.out.print((i+1)+" ");
			}
			else {
				System.out.print(i-stack.peek()+" ");
			}
			stack.push(i);
		}
	}
	public static void main(String[] args) throws Exception {
		int[] a= {12,14,10,15,6,10};
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
		findStockSpanOfArray(a);
	}
}

*/

/*
//Using Mystack package class MyStackIntPackage
import MyPackage.MyStackIntPackage;

class DSA{
	public static void main(String[] args) throws Exception {
		MyStackIntPackage s = new MyStackIntPackage();
		System.out.println(s.isEmpty());
//		System.out.println("size "+s.size());
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		System.out.println(s.isEmpty());
//		System.out.println("size "+s.size());
		System.out.println(s.peek());
//		System.out.println(s.pop());
//		System.out.println(s.pop());
//		System.out.println(s.pop());
	}
}
*/

/*
//Using MyStackCharPackage package class MyStackCharPackage
import MyStackCharPackage.MyStackCharPackage;
class DSA{
	public static void main(String[] args) throws Exception{
		MyStackCharPackage s=new MyStackCharPackage();
		s.push('i');
		s.push('r');
		s.push('a');
		s.push('h');
		System.out.println("size "+s.size());
		System.out.println("peek "+s.peek());
		System.out.println(s.pop());
		System.out.println(s.pop());



	}

}
*/

/*
//infix to postfix expressions => a+b*c = ab*+ && a+b*(c-d)/e = abcd-*e/+
import MyStackCharPackage.MyStackCharPackage;


import java.util.Scanner;

class DSA{
	static String convertInfixTOPostfix(String s) throws Exception {
		MyStackCharPackage stack = new MyStackCharPackage();
		String ans="";
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if(Character.isLetter(ch)) {
				ans+=ch;
			}
			else if(ch=='(') {
				stack.push(ch);
			}
			else if(ch==')') {
				while(stack.size()>0 && stack.peek()!='(') {
					char temp=stack.pop();
					ans+=temp;
				}
				stack.pop();
			}
			else {
				if(stack.size()>0 && prec(ch)>prec(stack.peek())) {
					stack.push(ch);
				}
				else{
					while(stack.size()>0 && prec(ch)<=prec(stack.peek())) {
						char temp=stack.pop();
						ans+=temp;
					}
					stack.push(ch);
				}
			}
		}

		while(stack.size()>0) {
			ans+=stack.pop();
		}

		return ans;
	}

	static int prec(char ch) {
		if(ch=='^') {
			return 3;
		}
		else if(ch=='*' || ch=='/') {
			return 2;
		}
		else if(ch=='+' || ch=='-') {
			return 1;
		}
		return 0;
	}

	public static void main(String[] args) throws Exception {
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		String ans="";
		String result=convertInfixTOPostfix(s);
		System.out.println(result);
	}
}

*/

//<-------------------------------------------" Queue Data Structure "-------------------------------------------------------->

/*
//23-9-2024
//Queue using an Array


class Queue{
	int[] ar;
	int front;
	int rear;
	int capacity;
	int size;
	Queue(int capacity){
		this.capacity=capacity;
		this.ar=new int[capacity];
		this.front=0;
		this.rear=-1;
		this.size=0;
	}

	void enQueue(int ele) {
		if(rear==capacity-1) {
			System.out.println("Queue is full");
			return;
		}
		ar[++rear]=ele;
		size++;
	}

	int deQueue() {
		if(front>rear) {
			System.out.println("Queue is empty");
			return -1;
		}
		size--;
		return ar[front++];
	}
	int size() {
		return size;
	}
	int getFront() {
		if(front>rear) { //size==0
			System.out.println("Queue is empty");
			return -1;
		}
		return ar[front];
	}

	int getRear() {
		if(size==0) {
			System.out.println("Queue is empty");
			return -1;
		}
		return ar[rear];
	}

	boolean isFull(){
		return rear==capacity-1;
	}

	boolean isEmpty(){
		return size==0;
	}
	void print() {
		System.out.println("Queue elements ");
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i]+" ");
		}
	}

	void reverse() {
		System.out.println("Reverse Queue are ");
		for (int i =  ar.length-1; i>=0; i--) {
			System.out.print(ar[i]+" ");
		}
	}
}


class DSA{
	public static void main(String[] args) {
		Queue queue=new Queue(5);

		queue.enQueue(10);
		queue.enQueue(20);
		queue.enQueue(30);
		queue.enQueue(40);
		queue.enQueue(50);

		queue.print();
		System.out.println();
		queue.reverse();



	}
}


*/

/*


// Circular Linked list using array

class Queue{
	int[] ar;
	int front;
	int rear;
	int capacity;
	int size;
	Queue(int capacity){
		this.capacity=capacity;
		this.ar=new int[capacity];
		this.front=0;
		this.rear=-1;
		this.size=0;
	}

	void enQueue(int ele) {  //changes done here to make it circular
		if(rear==capacity) {
			System.out.println("Queue is full");
			return;
		}
		rear=(rear+1)%capacity;
		ar[rear]=ele;
		size++;
	}

	int deQueue() {//changes done here to make it circular
		if(size==0) {
			System.out.println("Queue is empty");
			return -1;
		}
		else {
			int ele=ar[front++];
			front=(front+1)%capacity;
			size--;
			return ele;
		}


	}

	int size() {
		return size;
	}
	int getFront() {
		if(size==0) { //size==0
			System.out.println("Queue is empty");
			return -1;
		}
		return ar[front];
	}

	int getRear() {
		if(size==0) {
			System.out.println("Queue is empty");
			return -1;
		}
		return ar[rear];
	}

	boolean isFull(){
		return rear==capacity;
	}

	boolean isEmpty(){
		return size==0;
	}
	void print() {
		System.out.println("Queue elements ");
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i]+" ");
		}
	}

	void reverse() {
		System.out.println("Reverse Queue are ");
		for (int i =  ar.length-1; i>=0; i--) {
			System.out.print(ar[i]+" ");
		}
	}



}
class DSA{
	public static void main(String[] args) {
		Queue q=new Queue(5);
		q.enQueue(1);
		q.enQueue(2);
		q.enQueue(3);
		q.enQueue(4);
		q.enQueue(5);
		q.print();


	}
}


*/

/*

//Queue using LinkedList

class Node{
	Node next;
	int data;
	Node(int data){
		this.data=data;
	}
}
class Queue{
	Node front;
	Node rear;
	int size;
	void enQueue(int ele) {
		Node temp=new Node(ele);
		size++;
		if(front ==null) {
			front=temp;
			rear=temp;
		}
		else {
			rear.next=temp;
			rear=rear.next;//or temp
		}
	}

	int deQueue() {
		if(isEmpty()) {
			System.out.println("Queue is empty");
			return -1;
		}
		else {
			size--;
			int ele=front.data;
			if(front.next==null) {
				front=null;
				rear=null;
			}else {

			Node temp=front;
			front=front.next;
			temp.next=null;
			}

			return ele;
		}
	}
	int size() {
		return size;
	}

	boolean isEmpty() {
		return front==null;
	}

	int getFront() {
		if(isEmpty()) {
			return-1;
		}
		return front.data;
	}

	int getRear() {
		if(isEmpty()) {
			return-1;
		}
		return rear.data;
	}
}

class DSA{
	public static void main(String[] args) {
		Queue q = new Queue();
		q.enQueue(10);
		q.enQueue(20);
		q.enQueue(30);
		q.enQueue(40);
		q.enQueue(50);

		System.out.println(q.size());
		System.out.println(q.getFront());
		System.out.println(q.getRear());
		System.out.println(q.deQueue());
		System.out.println(q.deQueue());
		System.out.println(q.deQueue());
		System.out.println(q.deQueue());
		System.out.println(q.deQueue());
		System.out.println();
		System.out.println(q.getFront());
		System.out.println(q.getRear());

	}
}

*/

/*
//26-9-2024
//'5' & '6' number series
class Node{
	Node next;
	String data;
	Node(String data){
		this.data=data;
	}
}
class Queue{
	Node front;
	Node rear;
	int size;
	void enQueue(String ele) {
		Node temp=new Node(ele);
		size++;
		if(front ==null) {
			front=temp;
			rear=temp;
		}
		else {
			rear.next=temp;
			rear=rear.next;
		}
	}

	String deQueue() {
		if(isEmpty()) {
			System.out.println("Queue is empty");
			return null;
		}
		else {
			size--;
			String ele=front.data;
			if(front.next==null) {
				front=null;
				rear=null;
			}else {

			Node temp=front;
			front=front.next;
			temp.next=null;
			}

			return ele;
		}
	}
	boolean isEmpty() {
		return front==null;
	}
}
class DSA{
	public static void main(String[] args) {
		Queue q=new Queue();
		q.enQueue("5");
		q.enQueue("6");
		int n=10;
		for(int i=0;i<n;i++) {
			String temp=q.deQueue();
			System.out.println((i+1)+"->"+temp);
			q.enQueue(temp+"5");
			q.enQueue(temp+"6");
		}
	}
}

*/

/*

//26-9-2024
//Double LinkedList

class Node {
	Node next;
	Node previous;
	int data;

	Node(int data) {
		this.data = data;
	}
}

class Dequeue {
	Node front;
	Node rear;
	int size;

	public Dequeue() {

	}

	void offerFirst(int ele) {// add first
		Node temp = new Node(ele);
		size++;
		if (front == null) {
			front = temp;
			rear = temp;
		} else {
			temp.next=front;
			front.previous = temp;
			front = temp;
		}
	}

	void offerLast(int ele) {// add last
		Node temp = new Node(ele);
		size++;
		if (front == null) {
			front = temp;
			rear = temp;
		} else {

			rear.next = temp;
			temp.previous=rear;
			rear = rear.next;
		}
	}

	int pollFirst() {// add first
		if (front == null) {
			//System.out.println("Queue is empty");
			return -1;
		} else if (front.next== null) {
			size--;
			int ele = front.data;
			front = null;
			rear = null;
			return ele;

		} else if (front.next!= null) {
			int ele = front.
			data;
			Node cur = front;
			front = front.next;
			front.previous = null;
			cur.next = null;
			size--;
			return ele;
		}
		return -1;
	}

	int pollLast() {// add last
		if (front == null) {
			return -1;
		} else if (front.next == null) {
			int ele = front.data;
			front = null;
			rear = null;
			size--;
			return ele;
		} else if (front.next != null) {
			int ele = rear.data;
			Node cur = rear;
			rear = rear.previous;
			cur.previous = null;
			rear.next = null;
			size--;
			return ele;
		}
		return -1;
	}

	 int peekFirst() {
		 if(size==0) {
			 return -1;
		 }
		 return front.data;
	 }

	 int peekLast() {
		 if(size==0) {
			 return -1;
		 }
		 return rear.data;
	 }

	 int size() {
		 return size;
	 }
}

class DSA {

	static void maxEleOfSubArray(int[] a,int k) {
		Dequeue dq = new Dequeue();

		for (int i = 0; i < k; i++) {
			while (dq.size>0 && a[i]>=a[dq.peekLast()]) {
				dq.pollLast();
			}

			dq.offerLast(i);
		}

		for (int i = k; i < a.length; i++) {

			System.out.print(a[dq.peekFirst()]+" ");

			while (dq.size>0 && dq.peekFirst()<=i-k) {
				dq.pollFirst();
			}

			while (dq.size>0 && a[i]>=a[dq.peekLast()]) {
				dq.pollLast();
			}
			dq.offerLast(i);
		}

	}

	public static void main(String[] args) {
		int[] a= {12,10,9,15,20,10,8};
		int k=3;
		maxEleOfSubArray(a,k);
	}
}

*/

//<---------------------------------------------------------Tree Data Structure-------------------------------------------------------->

/*

//Tree structure
//InOrder,PreOrder & PostOrder
//27-09-2024

import java.util.Scanner;
import java.util.LinkedList;
import java.util.Queue;
class Node{
	Node left;
	Node right;
	int key;
	Node(int key){
		this.key=key;
	}
}

class DSA{

	static Node insert(Node root,int value) {//5-10-2024
		if(root ==null) {
			root=new Node(value);
			return root;
		}
		Queue<Node> q=new LinkedList<>();
		q.add(root);

		while(!q.isEmpty()) {//just traversing each node that's it
			Node cur=q.poll();

			if(cur.left==null) {
				cur.left=new Node(value);
				return root;
			}
			else {
				q.add(cur.left);
			}

			if(cur.right==null) {
				cur.right=new Node(value);
				return root;
			}
			else {
				q.add(cur.right);
			}
		}


		return root;
	}

	static void inOrder(Node root) {
		if(root!=null) {

			inOrder(root.left);
			System.out.print(root.key+" ");
			inOrder(root.right);
		}
	}

	static void preOrder(Node root) {
		if(root!=null) {
			System.out.print(root.key+" ");
			preOrder(root.left);
			preOrder(root.right);
		}
	}
	static void postOrder(Node root) {
		if(root!=null) {
			postOrder(root.left);
			postOrder(root.right);
			System.out.print(root.key+" ");
		}
	}

	static int height(Node root) {

		if(root==null) {
			return 0;
		}
		int lh= height(root.left);
	    int rh= height(root.left);
		return Math.max(lh, rh)+1;
	}

	static void printNodeAtDist(Node root,int k) {
		if(root!=null) {
			if(k==0) {
				System.out.print(root.key+" ");
			}
			else {
				printNodeAtDist(root.right,k-1);
				printNodeAtDist(root.left,k-1);
			}
		}
	}

	static int size(Node root) {
		if(root==null) {
			return 0;
		}
		else {
			int ls =size(root.left);
		    int rs =size(root.right);
		    return ls+rs+1;
		}

	}

	static int max(Node root) {
		if(root==null) {
			return Integer.MIN_VALUE;
		}
		int leftMax=max(root.left);
		int rightMax=max(root.right);
		return Math.max(Math.max(leftMax, rightMax),root.key);
	}

	static int min(Node root) {
		if(root==null) {
			return Integer.MAX_VALUE;
		}
		int leftMax=max(root.left);
		int rightMax=max(root.right);
		return Math.min(Math.min(leftMax, rightMax),root.key);
	}


	static void levelOrderLeftToRight(Node root) {
		Queue<Node> q=new LinkedList<Node>();
		if(root!=null) {
			q.add(root);
			while(q.size()>0) {
				Node cur=q.poll();
				System.out.print(cur.key+" ");
				if(cur.left!=null) {
					q.add(cur.left);
				}
				if(cur.right!=null) {
					q.add(cur.right);
				}
			}
		}
		System.out.println();
	}
	static void levelOrderRightToLeft(Node root) {
		Queue<Node> q=new LinkedList<Node>();
		if(root!=null) {
			q.add(root);
			while(q.size()>0) {
				Node cur=q.poll();
				System.out.print(cur.key+" ");
				if(cur.right!=null) {
					q.add(cur.right);
				}
				if(cur.left!=null) {
					q.add(cur.left);
				}
			}
		}
		System.out.println();
	}

	static void levelOrderLineByLine1(Node root) {
		Queue<Node> q=new LinkedList<Node>();
		if(root!=null) {
			q.add(root);
			q.add(null);
			while(q.size()>1) {
				Node cur=q.poll();
				if(cur==null) {
					System.out.println();
					q.add(null);
				}
				else {
					System.out.print(cur.key+" ");
					if(cur.left!=null) {
						q.add(cur.left);
					}
					if(cur.right!=null) {
						q.add(cur.right);
					}
				}

			}
		}
		System.out.println();
	}

	static void levelOrderLineByLine2(Node root) {
		Queue<Node> q = new LinkedList<Node>();
		if (root != null) {
			q.add(root);
			while (q.size() > 0) {
				int count = q.size();

				for (int i = 0; i < count; i++) {
					Node cur = q.poll();
					System.out.print(cur.key + " ");

					if (cur.left != null) {
						q.add(cur.left);
					}
					if (cur.right != null) {
						q.add(cur.right);
					}
				}
				System.out.println();
			}
		}
	}

	static void levelOrderL_ByL_RightToLeft2(Node root) {
		Queue<Node> q = new LinkedList<Node>();
		if (root != null) {
			q.add(root);
			while (q.size() > 0) {
				int count = q.size();

				for (int i = 0; i < count; i++) {
					Node cur = q.poll();
					System.out.print(cur.key + " ");

					if (cur.right != null) {
						q.add(cur.right);
					}
					if (cur.left != null) {
						q.add(cur.left);
					}
				}
				System.out.println();
			}
		}
	}
	static void levelOrderLeftView(Node root) {
		Queue<Node> q = new LinkedList<Node>();
		if (root != null) {
			q.add(root);
			while (q.size() > 0) {
				int count = q.size();

				for (int i = 0; i < count; i++) {
					Node cur = q.poll();
					if(i==0) {
						System.out.print(cur.key + " ");
					}


					if (cur.right != null) {
						q.add(cur.right);
					}
					if (cur.left != null) {
						q.add(cur.left);
					}
				}
				System.out.println();
			}
		}
	}

	static void levelOrderRightView(Node root) {
		Queue<Node> q = new LinkedList<Node>();
		if (root != null) {
			q.add(root);
			while (q.size() > 0) {
				int count = q.size();

				for (int i = 0; i < count; i++) {
					Node cur = q.poll();
					if(i==count-1) {
						System.out.print(cur.key + " ");
					}


					if (cur.right != null) {
						q.add(cur.right);
					}
					if (cur.left != null) {
						q.add(cur.left);
					}
				}
				System.out.println();
			}
		}
	}


	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Node root = new Node(1);

//		insert(root,0);
//		insert(root,10);
//		insert(root,11);
//		insert(root,12);
//		insert(root,13);
		root.left= new Node(2);
		root.left.left= new Node(3);
		root.left.right= new Node(4);
		root.right= new Node(5);
		root.right.left= new Node(6);
		root.right.right= new Node(7);

//		root.left=new Node(2);
//		root.right=new Node(3);
//		root.left.left=new Node(4);
//		root.left.right=new Node(5);
//		root.left.right.right=new Node(50);
//		root.right.left=new Node(6);
//		root.right.right=new Node(7);
//		root.right.right.right=new Node(8);



		System.out.println("Level Order-levelOrderLeftToRight");
		levelOrderLeftToRight(root);
		System.out.println("Level Order-levelOrderRightToLeft");
		levelOrderRightToLeft(root);

		System.out.println("levelOrderLineByLineRightToLeft");
		levelOrderL_ByL_RightToLeft2(root);
		System.out.println("levelOrderLeftView");
		levelOrderLeftView(root);
		System.out.println("levelOrderRightView");
		levelOrderRightView(root);



//		printNodeAtDist(root,i);
//		int k=scan.nextInt();
//		 for(int i=0;i<=k;i++) {  //we get the breadth first/level order with this loop
//			 printNodeAtDist(root,i);
//			 //System.out.println();
//		 }

//output
//		4 2 5 1 6 3 7 inorder
//		1 2 4 5 3 6 7 preorder
//		4 5 2 6 7 3 1 postorder

	}
}

*/

/*

//29-9-2024
//BST-Binary Search Tree
//Apna college tree structure functions
import java.util.*;
class Node{
	int data;
	Node left;
	Node right;
	Node(int data){
		this.data=data;
	}
}

class DSA{

	static Node insert(Node root,int value) {
		if(root ==null) {
			root=new Node(value);
			return root;
		}
		if(value<root.data) {
			root.left=insert(root.left,value);
		}
		else{
			root.right=insert(root.right,value);
		}
		return root;

	}



	static void inOrder(Node root) {
		if(root!=null) {

			inOrder(root.left);
			System.out.print(root.data+" ");
			inOrder(root.right);
		}
	}

	static boolean search(Node root, int target) {
		if (root==null) {
			return false;
		}
		if(root.data>target) {
			return search(root.left,target);
		}

		else if(root.data==target) {
			return true;
		}

		else{
			return search(root.right,target);
		}
	}

	static Node delete(Node root,int target) {
		//traversing
		if(target<root.data) {
			root.left=delete(root.left,target);
		}
		else if (target>root.data){
			root.right=delete(root.right,target);
		}
		else {//root.data==target
			//case-1->No child
			if(root.left==null && root.right==null) {
				return null;
			}
			//case2->one Child
			if(root.left==null) {//
				return root.right;
			}
			else if(root.right==null) {//one child
				return root.left;
			}
			//case-3->two childs
			//The inOrderSuccessor function finds the leftmost node in the right subtree.
			Node IS=inOrderSuccessor(root.right);//case3
			root.data=IS.data;// Replace with successor's data
			root.right=delete(root.right,IS.data);// Delete successor
		}
		return root;
	}

	static  Node inOrderSuccessor(Node root) {
		while(root.left!=null) {
			root=root.left;
		}
		return root;

	}




	static void printInRange(Node root,int X,int Y) {
		if(root==null) {
			return;
		}
		if(root.data>=X && root.data<=Y) {
			printInRange(root.left,X,Y);
			System.out.print(root.data+" ");
			printInRange(root.right,X,Y);
		}
		else if(root.data>=Y) {
			printInRange(root.left,X,Y);
		}
		else {
			printInRange(root.right,X,Y);
		}
	}

	static void printRoot2Leaf(Node root,ArrayList<Integer> path) {
		if(root==null) {
			return;
		}
		path.add(root.data);

		if(root.left == null && root.right == null) {
			printPath(path);
		}
		else {//non-leaf
			printRoot2Leaf(root.left,path);
			printRoot2Leaf(root.right,path);
		}
		path.remove(path.size()-1);//backtracking line statement
	}

	static void printPath(ArrayList<Integer> path) {
		for (int i = 0; i < path.size(); i++) {
			System.out.print(path.get(i)+" ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
//		int[] a= {8,5,3,6,10,11,14};
		int [] a= {15,10,20,8,12,17,25};
		Node root=null;
		//root=insert(root,5);
		System.out.println(root);
		for (int i = 0; i < a.length; i++) {
			root=insert(root,a[i]);
		}

		inOrder(root);
//		System.out.println();

//		if(search(root,2)) {
//			System.out.println("Found");
//		}
//		else {
//			System.out.println("Not found");
//		}
		root=delete(root,15);
		System.out.println();
		inOrder(root);
//		System.out.println();
//		printInRange(root,1,3);
//		System.out.println();
//		printRoot2Leaf( root,new ArrayList<>() );
	}
}

*/



/*

//Tree Structure Using iterative approach
import java.util.Stack;

class Node {
 int key;
 Node left, right;

 Node(int item) {
     key = item;
     left = right = null;
 }
}

public class DSA {
 Node root;

 static void inOrderIterative(Node root) {
     Stack<Node> stack = new Stack<>();
     Node currentNode = root;

     while (currentNode != null || !stack.isEmpty()) {


         // Traverse to the leftmost node
         while (currentNode != null) {
             stack.push(currentNode); // Push current node onto stack
             currentNode = currentNode.left; // Move to left child
         }

         // Process the top node
         currentNode = stack.pop(); // Pop the top node
         System.out.print(currentNode.key + " "); // Process the node

         // Move to the right child
         currentNode = currentNode.right;
     }
 }

 static void preOrderIterative(Node root) {
     if (root == null) {
         return;
     }

     Stack<Node> stack = new Stack<>();
     stack.push(root); // Start with the root node

     while (!stack.isEmpty()) {
         Node currentNode = stack.pop(); // Get the top node
         System.out.print(currentNode.key + " "); // Process the node

         // Push right child first so that left child is processed next
         if (currentNode.right != null) {
             stack.push(currentNode.right);
         }
         if (currentNode.left != null) {
             stack.push(currentNode.left);
         }
     }
 }



 static void postOrderIterative(Node root) {
     if (root == null) {
         return;
     }

     Stack<Node> stack = new Stack<>();
     Node lastVisited = null;

     while (!stack.isEmpty() || root != null) {
         // Reach the leftmost node of the current node
         while (root != null) {
             stack.push(root);
             root = root.left;
         }

         // Peek the node from stack but don't pop it yet
         Node peekNode = stack.peek();

         // If the right child is null, or already visited, visit the node
         if (peekNode.right == null || peekNode.right == lastVisited) {
             System.out.print(peekNode.key + " ");
             lastVisited = stack.pop();
         } else {
             // If right child exists, move to the right child
             root = peekNode.right;
         }
         
     }
 }

 public static void main(String[] args) {
     DSA tree = new DSA();
     tree.root = new Node(1);
     tree.root.left = new Node(2);
     tree.root.right = new Node(3);
     tree.root.left.left = new Node(4);
     tree.root.left.right = new Node(5);

     System.out.println("Post-order traversal (iterative): ");
     tree.inOrderIterative(tree.root);
     System.out.println();
     tree.preOrderIterative(tree.root);
     System.out.println();
     tree.postOrderIterative(tree.root);


//   4 2 5 1 3
//		1 2 4 5 3
//		4 5 2 3 1

 }
}

*/


/*
//Heap Sort

class DSA{

	static void heapSort(int[] a) {
		int n=a.length;
		for(int i=n/2-1;i>=0;i--) {
			heapify(a,n,i);
		}

		for (int i = n-1; i >=1; i--) {
			int temp=a[0];
			a[0]=a[i];
			a[i]=temp;

			heapify(a,i,0);
		}
	}

	static void heapify(int[] a,int n,int i) {
		int largest=i;
		int left=2*i+1;
		int right=2*i+2;

		if(left<n && a[left]>a[largest]) {
			largest=left;
		}
		if(right<n && a[right]>a[largest]) {
			largest=right;
		}

		if(largest!=i) {
			int temp=a[i];
			a[i]=a[largest];
			a[largest]=temp;

			heapify(a,n,largest);
		}

	}

	public static void main(String[] args) {
		int[] a= {3,4,2,5,1,5};

		heapSort(a);

		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
	}
}


*/

//<---------------------------------Dynamic Programming----------------------------------------------------------->



//<------------------------------------------------------Graphs----------------------------------------------------------->



//1-10-2024
//Graph

/*



//Adjacency Matrix
class Graph {
    int[][] adjMatrix;
    int V; // number of vertices
    int E; // number of edges
    
    
    // Constructor
    Graph(int nodes) {
        this.V = nodes;
        this.E = 0;
        this.adjMatrix = new int[nodes][nodes]; 
    }

    // Method to add an edge
    void add(int u, int v) {
        adjMatrix[u][v] = 1; // For directed graph
        adjMatrix[v][u] = 1; // For undirected graph (comment this for directed)
        E++; // Increment the edge count
    }

    // Method to display the adjacency matrix
    void display() {
    	System.out.println(V+" vertices "+E+" edges ");
        for (int i = 0; i < adjMatrix.length; i++) {
        	System.out.print(i+ ": ");
            for (int j = 0; j < adjMatrix[i].length; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class DSA {
    public static void main(String[] args) {
        Graph g = new Graph(4); // Create a graph with 4 vertices


        // Adding edges
        g.add(0, 1);
        g.add(1, 2);
        g.add(2, 3);
        g.add(3, 0);
        
        
        
        // Displaying the adjacency matrix
        g.display();
    }
}




*/




/*
class Graph {
    int[][] adjMatrix;
    int V;

    Graph(int nodes) {
        V = nodes;
        adjMatrix = new int[nodes][nodes];  // Initialize a VxV matrix
    }

    // Add an edge between u and v (directed)
    void add(int u, int v) {
        adjMatrix[u][v] = 1; // Mark edge u -> v
    }


	void add(int u, int v, boolean isDirected) {
    	adjMatrix[u][v] = 1; // Add edge u -> v
    	if (!isDirected) {
        	adjMatrix[v][u] = 1; // Add edge v -> u for undirected graph
    	}
    	E++; // Increment edge count once for undirected or directed
	}



    // Remove an edge between u and v (directed)
    void remove(int u, int v) {
        adjMatrix[u][v] = 0; // Remove edge u -> v
    }

    void display() {
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

*/

/*

import java.util.LinkedList;

class Graph {
    LinkedList<Integer>[] adj;
    int V;
    int E;

    Graph(int nodes) {
        V = nodes;
        E = 0;
        adj = new LinkedList[nodes];
        for (int i = 0; i < V; i++) {
            adj[i] = new LinkedList<>();
        }
    }

    // Add an edge (directed graph)
    void add(int u, int v) {
        adj[u].add(v);
        E++;
    }

    // Remove an edge
    void remove(int u, int v) {
        if (adj[u].remove((Integer)v)) {
            E--;
        }
    }

    // Display the adjacency list
    void display() {
        for (int i = 0; i < V; i++) {
            System.out.print(i + ": ");
            for (int j : adj[i]) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}

public class DSA {
    public static void main(String[] args) {
        Graph g = new Graph(5);

        // Add some directed edges
        g.add(0, 1);
        g.add(0, 4);
        g.add(1, 2);
        g.add(1, 3);
        g.add(3, 4);

        // Display the graph's adjacency list
        System.out.println("Graph before removing an edge:");
        g.display();

        // Remove an edge
        g.remove(1, 3);

        // Display the graph after removing an edge
        System.out.println("Graph after removing edge 1->3:");
        g.display();
    }
}

*/




/*

//AdjancyList for undirected graph
import java.util.LinkedList;

class Graph{
	LinkedList<Integer>[] adj;
	int V;
	int E;
	Graph(int nodes){
		V=nodes;
		E=0;
		adj=new LinkedList[nodes];
		for (int i = 0; i < V; i++) {
			adj[i]=new LinkedList<>();
		}
	}

	void add(int u,int v) {
		adj[u].add(v);
		adj[v].add(u);
		E++;
	}

	 void display() {
	        for (int i = 0; i < V; i++) {
	            System.out.print(i + ": ");
	            for (int j : adj[i]) {
	                System.out.print(j + " ");
	            }
	            System.out.println();
	        }
	    }
}

class DSA{
	public static void main(String[] args) {
		 Graph g = new Graph(4); // Create a graph with 4 vertices

	        // Adding edges
	        g.add(0, 1);
	        g.add(1, 2);
	        g.add(2, 3);
	        g.add(3, 0);
	        g.display();
	}
}

*/



/*

//array of ArrayList
import java.util.*;
class DSA{
	static class Edge{
		int src;
		int dest;
		int weight;
		Edge(int s,int d,int w){
			this.src=s;
			this.dest=d;
			this.weight=w;
		}
	}

	static void createGraph(ArrayList<Edge> graph[]) {

		for (int i = 0; i < graph.length; i++) {//make the list empty instead of null
			graph[i]=new ArrayList<Edge>();
		}

		graph[0].add(new Edge(0,2,10));

		graph[1].add(new Edge(1,2,-1));
		graph[1].add(new Edge(1,3,2));

		graph[2].add(new Edge(2,0,4));
		graph[2].add(new Edge(2,1,5));
		graph[2].add(new Edge(2,3,1));

		graph[3].add(new Edge(3,2,-1));
		graph[3].add(new Edge(3,2,5));

//		graph[4].add(new Edge(9,10,0)); 
//		graph[4].add(new Edge(7,11,0));
	}


	static void breadthFirstTraversal(ArrayList<Edge> graph[],int V,boolean[] vis,int start) {
		Queue<Integer> q = new LinkedList<>();
		q.add(start);
		while(!q.isEmpty()) {
			int cur=q.remove();
			if(vis[cur]==false) {
				System.out.print(cur+" ");
				vis[cur]=true;

				for(int i=0;i<graph[cur].size();i++) {
					Edge e=graph[cur].get(i);
					q.add(e.dest);
				}
			}
		}
	}



	public static void main(String[] args) {
		int V=5;

		ArrayList<Edge> graph[] =new ArrayList[V];


		createGraph(graph);


		for (int i = 0; i < graph.length; i++) {
			System.out.print(i+"->");
			for (int j = 0; j < graph[i].size(); j++) {
			Edge e=graph[i].get(j);
			System.out.print(e.dest+" ");
			}
			System.out.println();
		}

		System.out.println();

		boolean[] vis=new boolean[V];

		for(int i=0;i<V;i++) {
			if(vis[i]==false) {
			breadthFirstTraversal(graph,V,vis,i);

			}
		}
	}
}

*/



/*


//10-11-2024

//undirected all operations
import java.util.*;

class Graph {
    // An ArrayList of LinkedLists to represent adjacency list
    private ArrayList<LinkedList<Integer>> adjList;
    private int V;  // Number of vertices

    // Constructor to initialize the graph with the number of vertices
    Graph(int vertices) {
        V = vertices;
        adjList = new ArrayList<>(V);//creating an object for ArrayList<LinkedList<Integer>>
        for (int i = 0; i < V; i++) {
            adjList.add(new LinkedList<>());
        }
    }



    // Method to add an edge to the graph (undirected by default)
    void addEdge(int u, int v) {
        adjList.get(u).add(v);  // Add v to u's list
        adjList.get(v).add(u);  // Add u to v's list (for undirected graph)
    }

    // Display the graph's adjacency list
    void displayGraph() {
        for (int i = 0; i < V; i++) {
            System.out.print("Vertex " + i + " -> ");
            for (Integer neighbor : adjList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    // Breadth-First Search level wise (BFS) traversal of the graph
    void bfsToPrint(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            // Explore all the adjacent vertices
            for (Integer neighbor : adjList.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }


    //DEPTH FIRST SEARCH GOING TO DEPTH AND then PRINTING them
    void dfsToPrint(int start) {
    	boolean[] visited=new boolean[V];
    	Stack<Integer> stack = new Stack<>();
    	stack.push(start);
    	visited[start]=true;
    	while(!stack.isEmpty()) {
    		int vertex=stack.pop();
    		System.out.print(vertex+" ");
    		for (Integer neighbor : adjList.get(vertex)) {
				if(!visited[neighbor]) {
					stack.push(neighbor);
					visited[neighbor]=true;
				}
			}
    	}
    	System.out.println();
    }



    public boolean hasCycle() {
    	boolean[] visited=new boolean[V];
    	// Check for cycles in all components of the graph
    	for (int i = 0; i < V ;i++) {
			if(!visited[i]) {
				if(dfs(i,-1,visited)) {
					return true;
				}
			}
		}
    	return false;
    }

    
    public boolean dfs(int vertex,int parent,boolean[] visited) {
    	visited[vertex]=true;
    	// Explore all the adjacent vertices
    	for(Integer neighbor:adjList.get(vertex)) {
    		// If the neighbor is not visited, do a DFS on it
    		if(!visited[neighbor]) {
    			if(dfs(neighbor,vertex,visited)) {
    				return true;
    			}
    		}
    		// If the neighbor is visited and is not the parent, a cycle is found
    		else if(neighbor !=parent) {
    			return true;
    		}
    	}
    	return false;
    }


    boolean bfsCycleDetection(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        int[] parent = new int[V];  // Parent array to track the parent of each node

        // Initialize parent array (with -1, meaning no parent for the start node)
        Arrays.fill(parent, -1);

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int vertex = queue.poll();

            // Explore all adjacent vertices
            for (Integer neighbor : adjList.get(vertex)) {
                if (!visited[neighbor]) {
                    // If the neighbor has not been visited, mark it and add it to the queue
                    visited[neighbor] = true;
                    parent[neighbor] = vertex;
                    queue.add(neighbor);
                } else if (parent[vertex] != neighbor) {
                    // If the neighbor has been visited and is not the parent, a cycle is detected
                    return true;
                }
            }
        }

        return false; // No cycle found
    }


    boolean isBipartite() {
        int[] colors = new int[V];  // Array to store color of each vertex
        Arrays.fill(colors, -1);    // Initialize all vertices with color -1 (uncolored)

        // Check all components of the graph
        for (int i = 0; i < V; i++) {
            if (colors[i] == -1) {  // If the vertex is not colored, start a BFS from it
                if (!bfsCheckBipartite(i, colors)) {
                    return false;  // If any component is not bipartite, return false
                }
            }
        }
        return true;  // If all components are bipartite
    }


    // BFS to check bipartite for a component starting from vertex `src`
    public boolean bfsCheckBipartite(int src, int[] colors) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(src);
        colors[src] = 0;  // Assign the first color (0)

        while (!queue.isEmpty()) {
            int vertex = queue.poll();

            // Explore all adjacent vertices
            for (Integer neighbor : adjList.get(vertex)) {
                if (colors[neighbor] == -1) {
                    // If the neighbor is not colored, color it with the opposite color
                    colors[neighbor] = 1 - colors[vertex];
                    queue.add(neighbor);
                } else if (colors[neighbor] == colors[vertex]) {
                    // If the neighbor has the same color, the graph is not bipartite
                    return false;
                }
            }
        }
        return true;
    }


    boolean isBipartiteDfs() {
        int[] colors = new int[V];  // Array to store color of each vertex
        Arrays.fill(colors, -1);    // Initialize all vertices with color -1 (uncolored)

        // Check all components of the graph
        for (int i = 0; i < V; i++) {
            if (colors[i] == -1) {  // If the vertex is not colored, start DFS from it
                if (!dfsCheckBipartite(i, colors)) {
                    return false;  // If any component is not bipartite, return false
                }
            }
        }
        return true;  // If all components are bipartite
    }

    // DFS to check bipartite for a component starting from vertex `src`
    private boolean dfsCheckBipartite(int vertex, int[] colors) {
        // Explore all adjacent vertices of the current vertex
        for (Integer neighbor : adjList.get(vertex)) {
            if (colors[neighbor] == -1) {
                // If the neighbor is not colored, assign it the opposite color
                colors[neighbor] = 1 - colors[vertex];
                if (!dfsCheckBipartite(neighbor, colors)) {
                    return false;  // If any DFS call fails, the graph is not bipartite
                }
            } else if (colors[neighbor] == colors[vertex]) {
                // If the neighbor has the same color as the current vertex, the graph is not bipartite
                return false;
            }
        }

        return true;  // Continue DFS traversal for the next node
    }


//    private boolean dfsCheckBipartite(int vertex, int[] colors) {
//        // If this vertex is uncolored, color it
//        if (colors[vertex] == -1) {
//            colors[vertex] = 0;  // Initially color the source vertex as '0'
//        }
//
//        // Explore all adjacent vertices of the current vertex
//        for (Integer neighborVertex : adjList.get(vertex)) {
////            int neighborVertex = neighbor.destination;
//
//            if (colors[neighborVertex] == -1) {
//                // If the neighbor is not colored, assign it the opposite color
//                colors[neighborVertex] = 1 - colors[vertex];  // Opposite color to the current vertex
//                if (!dfsCheckBipartite(neighborVertex, colors)) {
//                    return false;  // If any DFS call fails, the graph is not bipartite
//                }
//            } else if (colors[neighborVertex] == colors[vertex]) {
//                // If the neighbor has the same color as the current vertex, the graph is not bipartite
//                return false;
//            }
//        }
//        return true;
//    }

}


public class DSA {
    public static void main(String[] args) {
        Graph g = new Graph(6);  // Create a graph with 5 vertices

        // Adding edges
//        g.addEdge(1, 2);
//        g.addEdge(2, 3);
//        g.addEdge(3, 4);
//        g.addEdge(4, 5);
//        g.addEdge(5, 6);
//        g.addEdge(6, 7);
//        g.addEdge(1, 6);

//        g.addEdge(0, 1);
//        g.addEdge(1, 2);
//        g.addEdge(2, 3);
//        g.addEdge(3, 4);
//        g.addEdge(4, 5);
//        g.addEdge(5, 6);
//        g.addEdge(6, 1);

        g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(5, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 1);
        g.addEdge(4, 1);


        // Display the adjacency list representation of the graph
        System.out.println("Adjacency List Representation:");
        g.displayGraph();
//
        // Perform BFS starting from vertex 0
        System.out.println("\nBFS starting from vertex 0:");
        g.bfsToPrint(1);
//
//        System.out.println("\nDFS starting from vertex 0:");
//        g.dfsToPrint(1);
//
//        boolean res=g.hasCycle();
//        System.out.println("hasCycle dfs -> "+res);
//
//        boolean resbfs=g.bfsCycleDetection(1);
//        System.out.println("hasCycle bfs -> "+resbfs);
//
//        boolean isbipartite=g.isBipartite();
//        System.out.println("isbipartite bfs -> "+isbipartite);
        boolean isbipartitedfs=g.isBipartiteDfs();
        System.out.println("isbipartite dfs -> "+isbipartitedfs);

    }
}


*/



/*

//17-11-2024
//topological sort and Cycle detection directed graph
import java.util.*;
class Graph {
	int V;
	ArrayList<LinkedList<Integer>> adjList;
	Graph(int V){
		this.V=V;
		adjList=new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adjList.add(new LinkedList<Integer>());
		}
	}

	void addEdge(int u,int v) {
		adjList.get(u).add(v);
	}

	void display() {
		for (int i = 0; i < V; i++) {
			System.out.print(i+"->");
			for (Integer neighbor : adjList.get(i)) {
				System.out.print(neighbor+" ");
			}
			System.out.println();
		}
	}
	
	boolean hasCycle() {
		int[] visited=new int[V];
		int[] pathVisited=new int[V];
		for(int i=0;i<V;i++) {
			if(visited[i]==0) {
				if(dfs(i,visited,pathVisited)) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	 boolean dfs(int vertex, int[] visited, int[] pathVisited) {
		visited[vertex]=1;
		pathVisited[vertex]=1;
		for(Integer neighbor:adjList.get(vertex)) {
			if(visited[neighbor]==0) {
				if(dfs(neighbor, visited, pathVisited)) {
					return true;
				}
			}else if(pathVisited[neighbor]==1) {
				return true;
			}
		}
		pathVisited[vertex]=0;
		
		return false;
	}

	 
	int[] topoSortdfs() {
		System.out.println("TopoSort using DFS");
		int[] visited=new int[V];
		Stack<Integer> stack=new Stack<>();
		for (int i = 0; i < V; i++) {
			if(visited[i]==0) {
				topoSortDfs(i,visited,stack);
			}
		}

		int[] ans=new int[V];
		int i=0;
		while(!stack.isEmpty()) {
			ans[i++]=stack.pop();
		}
		return ans;
	}


	void topoSortDfs(int vertex,int[] visited,Stack<Integer> stack) {
		visited[vertex]=1;
		for(Integer neighbor:adjList.get(vertex)) {
			if(visited[neighbor]==0) {
				topoSortDfs(neighbor, visited, stack);
			}
		}
		stack.push(vertex);
	}

	
	int[] topoSortbfs() {
		System.out.println("TopoSort using BFS");
		int[] toposortArray=new int[V];
		int[] inDegree=new int[V];
		for(int i=0;i<V;i++) {
			for(Integer neighbor:adjList.get(i) ) {
				inDegree[neighbor]++;
			}
		}
//		for(int i=0;i<inDegree.length;i++) {
//			System.out.print(inDegree[i]+" ");
//		}
		Queue<Integer> q=new LinkedList<Integer>();
		for(int i=0;i<inDegree.length;i++) {
			if(inDegree[i]==0) {
				q.add(i);
			}
		}
		int i=0;
		while(!q.isEmpty()) {
			int vertex=q.poll();
			toposortArray[i++]=vertex;
			for(Integer neighbor:adjList.get(vertex)) {
				inDegree[neighbor]--;
				if(inDegree[neighbor]==0) {
					q.add(neighbor);
				}
			}
		}

		return toposortArray;
	}
}


class DSA{
	public static void main(String[] args) {
		Graph g = new Graph(6);
		g.addEdge(5, 0);
        g.addEdge(4, 0);
        g.addEdge(5, 2);
//        g.addEdge(2, 3);
        g.addEdge(3, 1);
        g.addEdge(4, 1);
		g.display();


		
		System.err.println("HAS CYCLE "+g.hasCycle());
		int[] resultdfs=g.topoSortdfs();
		for(int i=0;i<resultdfs.length;i++) {
			System.out.print(resultdfs[i]+" ");
		}
		System.out.println();


		int[] resultbfs=g.topoSortbfs();
		for(int i=0;i<resultbfs.length;i++) {
			System.out.print(resultbfs[i]+" ");
		}
		System.out.println();

	}
}

*/




//11-11-2024
//directed and weighted graph
import java.util.*;

class Graph {
	int V;// no. of vertices
	ArrayList<LinkedList<Edge>> adjList;

	class Edge {//extra class
		int destination;
		int weight;

		Edge(int destination, int weight) {
			this.destination = destination;
			this.weight = weight;
		}
	}

	Graph(int vertices) {
		this.V = vertices;
		this.adjList = new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adjList.add(new LinkedList<>());

		}
	}

	void addEdge(int u, int v, int weight) {
		adjList.get(u).add(new Edge(v, weight));
	}

	void displayGraph() {
		for (int i = 0; i < V; i++) {
			System.out.print("vertex: " + i + "->");
			for (Edge edge : adjList.get(i)) {
				{
					System.out.print("[" + edge.destination + "," + edge.weight + "]");
				}

			}
			System.out.println();
		}
	}

	private void topologicalSortUtil(int u, boolean[] visited, Stack<Integer> stack) {
		visited[u] = true;

		// Visit all neighbors of the current vertex
		for (Edge edge : adjList.get(u)) {
			if (!visited[edge.destination]) {
				topologicalSortUtil(edge.destination, visited, stack);
			}
		}

		// Push the current vertex to stack which stores the result
		stack.push(u);
	}

	// Method to find the shortest path in a  n using topological sort
	void shortestPath(int source) {
		// Step 1: Get topological sort order
		Stack<Integer> stack = new Stack<>();
		boolean[] visited = new boolean[V];

		// Perform DFS for all vertices that have not been visited
		for (int i = 0; i < V; i++) {
			if (!visited[i]) {
				topologicalSortUtil(i, visited, stack);
			}
		}

		// Step 2: Initialize distances to all vertices as infinity
		int[] dist = new int[V];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[source] = 0; // Distance to source is 0

		// Step 3: Process vertices in topological order
		while (!stack.isEmpty()) {
			int u = stack.pop();

			// If the current vertex has an infinite distance, skip it
			if (dist[u] == Integer.MAX_VALUE){
				continue;
			}

			// Update distances to all adjacent vertices of u
			for (Edge edge : adjList.get(u)) {
				int v = edge.destination;
				int weight = edge.weight;

				// Relax the edge if a shorter path is found
				if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
					dist[v] = dist[u] + weight;
				}
			}
		}
		System.out.println("Shortest distances from source vertex " + source + ":");
        for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + i + " is unreachable.");
            } else {
                System.out.println("Vertex " + i + " -> " + dist[i]);
            }
        }
	}


	void dijkstra(int source) {
        // Distance array to store the shortest distance from the source to each vertex
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE); // Initialize all distances as infinity
        dist[source] = 0; // Distance to source is 0

        // Priority Queue (Min-Heap) to store nodes and their distances
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));
        pq.offer(new Edge(source, 0)); // Start with the source node

        // Process the graph
        while (!pq.isEmpty()) {
            // Get the vertex with the minimum distance
            Edge current = pq.poll();
            int u = current.destination;
            int currentDist = current.weight;

            // If the current distance is already greater than the stored one, skip processing
            if (currentDist > dist[u]) {
                continue;
            }

            // Relax edges
            for (Edge edge : adjList.get(u)) {
                int v = edge.destination;
                int weight = edge.weight;

                // If a shorter path is found
                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.offer(new Edge(v, dist[v])); // Push updated distance to priority queue
                }
            }
        }

        // Print the shortest distances
        System.out.println("Shortest distances from node " + source + ":");
        for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Node " + i + " is unreachable.");
            } else {
                System.out.println("Node " + i + ": " + dist[i]);
            }
        }
    }


	void dijkstraPractice(int source) {
		int[] dist=new int[V];
		Arrays.fill(dist,Integer.MAX_VALUE);
		dist[source]=0;
		PriorityQueue<Edge> pq=new PriorityQueue<>(Comparator.comparingInt(a->a.weight));
		pq.offer(new Edge(source,0));

		while(!pq.isEmpty()) {
			Edge current=pq.poll();
			int u=current.destination;
			int curDistance=current.weight;
			if(curDistance>dist[u]) {
				continue;
			}

			for (Edge edge : adjList.get(u)) {
				int v=edge.destination;
				int weight=edge.weight;
				if(dist[u]+weight<dist[v]) {
					dist[v]=dist[u]+weight;
					pq.offer(new Edge(v,dist[v]));
				}
			}

		}
		System.out.println("Shortest distances from node " + source + ":");
		for (int i = 0; i < V; i++) {
			if (dist[i]==Integer.MAX_VALUE) {
				System.out.println("Node "+i+"->Unreachable distance");
			} else {
				System.out.println("Node "+i+"->"+dist[i]+" unit distance");
			}
		}
	}

	 void bellmanFord(int source) {
	        // Array to store the shortest distance from the source to each vertex
	        int[] dist = new int[V];
	        Arrays.fill(dist, Integer.MAX_VALUE); // Initialize all distances to infinity
	        dist[source] = 0; // Distance to source is 0

	        // Relax all edges V-1 times
	        for (int i = 1; i < V; i++) {//or 0 to v-1
	            for (int u = 0; u < V; u++) {
	                for (Edge edge : adjList.get(u)) {
	                    int v = edge.destination;
	                    int weight = edge.weight;

	                    // Relax the edge if a shorter path is found
	                    if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
	                        dist[v] = dist[u] + weight;
	                    }
	                }
	            }
	        }

	        // Check for negative weight cycles
	        for (int u = 0; u < V; u++) {
	            for (Edge edge : adjList.get(u)) {
	                int v = edge.destination;
	                int weight = edge.weight;

	                // If we can still relax an edge, then there is a negative weight cycle
	                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
	                    System.out.println("Graph contains negative weight cycle");
	                    return;
	                }
	            }
	        }

	        // Print the shortest distances from the source
	        System.out.println("Shortest distances from source vertex " + source + ":");
	        for (int i = 0; i < V; i++) {
	            if (dist[i] == Integer.MAX_VALUE) {
	                System.out.println("Vertex " + i + " is unreachable.");
	            } else {
	                System.out.println("Vertex " + i + ": " + dist[i]);
	            }
	        }
	    }


	 void primsAlgorithm1(int source) {
		 boolean[] visit=new boolean[V];
		 int minWeight=0;
		 PriorityQueue<Edge> pq=new PriorityQueue<Edge>(Comparator.comparingInt(a->a.weight));
		 for(Edge edge:adjList.get(source)) {
			 pq.add(edge);
		 }
		 visit[source]=true;
		 while(!pq.isEmpty()) {
			Edge edge=pq.poll();
			int u=edge.destination;
			if(visit[u]) {
				continue;
			}
			minWeight+=edge.weight;
			visit[u]=true;
			System.out.println("Edge weight "+edge.weight);
			for(Edge neighbor:adjList.get(u)) {
				int v=neighbor.destination;
				if(!visit[v]) {
					pq.add(neighbor);
				}
			}
		 }
		 System.out.println("Total weight "+minWeight);


	 }

	 //23-11-24
	 void primsAlgorithm() {
	        // To track which vertices are in the MST
	        boolean[] inMST = new boolean[V];

	        // Min-heap to get the minimum weight edge
	        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));

	        // Start from vertex 0
	        inMST[0] = true;

	        // Add all edges from vertex 0 to the priority queue
	        for (Edge edge : adjList.get(0)) {
	            pq.add(edge);
	        }

	        // To keep track of the MST edges
	        int mstWeight = 0;
	        System.out.println("Edges in the Minimum Spanning Tree:");

	        // Number of edges added to MST will be V - 1
	        while (!pq.isEmpty()) {
	            Edge edge = pq.poll();
	            int u = edge.destination;

	            // If the vertex is already in MST, ignore it
	            if (inMST[u]) continue;

	            // Include this edge in the MST
	            mstWeight += edge.weight;
	            inMST[u] = true;
	            System.out.println("Edge: " + edge.weight);

	            // Add all edges from this vertex to the priority queue
	            for (Edge nextEdge : adjList.get(u)) {
	                if (!inMST[nextEdge.destination]) {
	                    pq.add(nextEdge);
	                }
	            }
	        }

	        System.out.println("Total weight of MST: " + mstWeight);
	    }

	 //30-11-2024
	 void floydWarshall() {//shortest path 
	        // Create the distance matrix, initialized to infinity
	        int[][] dist = new int[V][V];
	        final int INF = Integer.MAX_VALUE / 2; // Use a large value to represent infinity

	        // Initialize the distance matrix
	        for (int i = 0; i < V; i++) {
	            for (int j = 0; j < V; j++) {
	                if (i == j) {
	                    dist[i][j] = 0; // The distance from a vertex to itself is 0
	                } else {
	                    dist[i][j] = INF; // Initially, set distances to "infinity"
	                }
	            }
	        }

	        // Populate the distance matrix with the edge weights
	        for (int u = 0; u < V; u++) {
	            for (Edge edge : adjList.get(u)) {
	                dist[u][edge.destination] = edge.weight; // Set the direct edge distances
	            }
	        }



	        // Floyd-Warshall core algorithm
	        for (int k = 0; k < V; k++) {//verticesf
	            for (int i = 0; i < V; i++) {
	                for (int j = 0; j < V; j++) {
	                    if (dist[i][k] != INF && dist[k][j] != INF && dist[i][j] > dist[i][k] + dist[k][j]) {
	                        dist[i][j] = dist[i][k] + dist[k][j];
	                    }
	                }
	            }
	        }


	        //for negative cycle
	        for(int i=0;i<V;i++) {
	        	if(dist[i][i]< 0) {
	        		System.out.println("Have negative cycle");
	        		return;
	        	}
	        }


	        // Print the resulting shortest path distance matrix
	        System.out.println("Shortest distances between every pair of vertices:");
	        for (int i = 0; i < V; i++) {
	        	System.out.print("vertex :"+i+" -> ");
	            for (int j = 0; j < V; j++) {
	                if (dist[i][j] == INF) {
	                    System.out.print("INF ");
	                } else {
	                    System.out.print(dist[i][j] + " ");
	                }
	            }
	            System.out.println();
	        }
//	        System.out.println("from vetext "+from+" to "+to+" is "+dist[from][to]+" unit");
	 }



}

class DSA {
	public static void main(String[] args) {
		Graph g = new Graph(6);

//		g.addEdge(0, 1, 5);
//        g.addEdge(0, 2, 3);
//        g.addEdge(1, 3, 6);
//        g.addEdge(1, 2, 2);
//        g.addEdge(2, 4, 4);
//        g.addEdge(2, 5, 2);
//        g.addEdge(2, 3, 7);
//        g.addEdge(3, 5, 1);
//        g.addEdge(3, 4, -1);
//        g.addEdge(4, 5, -2);

		//BellMan-Ford
		g.addEdge(3,2,6);
		g.addEdge(5,3,1);
		g.addEdge(0,1,5);
		g.addEdge(1,5,-3);
		g.addEdge(1,2,-2);
		g.addEdge(3,4,-2);
		g.addEdge(2,4,3);
        
////		Negative cycle
//		Graph g = new Graph(4);
//		g.addEdge(1, 2, -2);
//		g.addEdge(2, 3, -1);
//		g.addEdge(3, 1, 2);

		g.displayGraph();

//		g.bellmanFord(1);
//		g.primsAlgorithm();
//		g.primsAlgorithm1(0);
		g.floydWarshall();
//		g.floydWarshall(0,4);
	}
}





/*


//23-11-2024
//Kruskal's Algorithm
//constant time complexity
import java.util.*;

class Graph {
    int V; // Number of vertices
    ArrayList<Edge> edges; // List of all edges in the graph

    class Edge {
        int u, v, weight;

        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    // Constructor to initialize the graph
    Graph(int vertices) {
        this.V = vertices;
        edges = new ArrayList<>();
    }

    // Add an edge to the graph
    void addEdge(int u, int v, int weight) {
        edges.add(new Edge(u, v, weight));
    }

    // Disjoint Set (Union-Find) Helper Class with Union by Rank and Path Compression
    class DisjointSet {
        int[] parent;
        int[] rank;

        // Constructor to initialize parent and rank arrays
        DisjointSet(int n) {
            parent = new int[n];
            rank = new int[n];

            // Initially, each vertex is its own parent
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        // Find with Path Compression
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }

        // Union by Rank
        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX != rootY) {
                // Union by rank
                if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }

    // Kruskal's Algorithm to find the MST
    void kruskalMST() {
        // Step 1: Sort all the edges in non-decreasing order of their weight
        edges.sort(Comparator.comparingInt(e -> e.weight));

        // Step 2: Create a Disjoint Set to track the connected components
        DisjointSet ds = new DisjointSet(V);

        // Step 3: Iterate over all edges and construct the MST
        ArrayList<Edge> mst = new ArrayList<>();
        int mstWeight = 0;

        for (Edge edge : edges) {
            int u = edge.u;
            int v = edge.v;

            // Step 3.1: If u and v are not in the same set, add the edge to MST
            if (ds.find(u) != ds.find(v)) {
                ds.union(u, v);
                mst.add(edge);
                mstWeight += edge.weight;
            }
        }

        // Step 4: Output the MST
        System.out.println("Edges in MST:");
        for (Edge edge : mst) {
            System.out.println(edge.u + " - " + edge.v + " : " + edge.weight);
        }
        System.out.println("Total weight of MST: " + mstWeight);
    }
}

public class DSA {
    public static void main(String[] args) {
        // Create a graph with 6 vertices
        Graph g = new Graph(6);

        // Add edges to the graph
        g.addEdge(3,2,6);
		g.addEdge(5,3,1);
		g.addEdge(0,1,5);
		g.addEdge(1,5,-3);
		g.addEdge(1,2,-2);
		g.addEdge(3,4,-2);
		g.addEdge(2,4,3);

        // Call Kruskal's algorithm to find the MST
        g.kruskalMST();
    }
}




*/

/*

//AdjancyMatrix
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class GraphMatrix {
	 static int[][] adjMatrix;
	 int V; // Number of vertices

	// Constructor to initialize the graph with the number of vertices
	GraphMatrix(int vertices) {
		V = vertices;
		adjMatrix = new int[V][V]; // Create a matrix of size VxV initialized to 0
	}

	// Method to add an edge to the graph (undirected by default)
	void addEdge(int u, int v) {
		adjMatrix[u][v] = 1; // Mark the edge from u to v
		adjMatrix[v][u] = 1; // Mark the edge from v to u (for undirected graph)
	}

	// Display the graph's adjacency matrix
	void displayGraph() {
		System.out.println("Adjacency Matrix Representation:");
		for (int i = 0; i < V; i++) {
			for (int j = 0; j < V; j++) {
				System.out.print(adjMatrix[i][j] + " ");
			}
			System.out.println();
		}
	}

	// BFS traversal of the graph
	void bfs(int start) {
		boolean[] visited = new boolean[V];
		Queue<Integer> queue = new LinkedList<>();
		queue.add(start);
		visited[start] = true;

		while (!queue.isEmpty()) {
			int vertex = queue.poll();
			System.out.print(vertex + " ");

			// Explore all the adjacent vertices using the adjacency matrix

			for (int i = 0; i < V; i++) {
				if (adjMatrix[vertex][i] == 1 && !visited[i]) {
					visited[i] = true;
					queue.add(i);
				}
			}
		}
			System.out.println();
	}

	//DFS
	void dfs(int start) {
		boolean[] visited=new boolean[V];
		visited[start]=true;
		Stack<Integer> stack=new Stack<>();
		stack.push(start);
		while(!stack.isEmpty()) {
			int vertex=stack.pop();
			System.out.print(vertex+" ");
			for(int i=0;i<V;i++) {
				if(adjMatrix[vertex][i]==1 && !visited[i]) {
					visited[i]=true;
					stack.push(i);
				}
			}
		}
		System.out.println();
	}




}

public class DSA {
	public static void main(String[] args) {
		GraphMatrix g = new GraphMatrix(5); // Create a graph with 5 vertices

		// Adding edges
		g.addEdge(0, 1);
		g.addEdge(0, 2);
		g.addEdge(1, 2);
		g.addEdge(1, 3);
		g.addEdge(3, 4);

		// Display the adjacency matrix representation of the graph
		g.displayGraph();

		// Perform BFS starting from vertex 0
		System.out.println("\nBFS starting from vertex 0:");
		g.bfs(0);
		System.out.println("\nDFS starting from vertex 0:");
		g.dfs(0);


	}
}



*/



/*


//10-11-2024
//FOOLDFILL
//FLOODFILL in 2D matrix
//Flood Fill is typically applied on 2D grids or images only,
//where each "cell" is filled with a specific color or value.

//Flood Fill should be applied to a 2D grid(martix), not a graph

class ImageGrid {
	void floodFill(int[][] image, int row, int col, int newColor) {
		int originalColor = image[row][col];
		if (originalColor == newColor) {
			return;
		}
		dfs(image, row, col, originalColor, newColor);
	}

	void dfs(int[][] image, int row, int col, int originalColor, int newColor) {
		// Check for out-of-bounds or if the current pixel is not the original color
		if (row < 0 || col < 0 || row >= image.length || col >= image[row].length || image[row][col] != originalColor) {
			return;
		}
		// Change the color of the current pixel
		image[row][col] = newColor;
		// Explore the 4 adjacent neighbors (up, down, left, right)
		dfs(image, row + 1, col, originalColor, newColor);// down
		dfs(image, row - 1, col, originalColor, newColor);// up
		dfs(image, row, col + 1, originalColor, newColor);// right
		dfs(image, row, col - 1, originalColor, newColor);// left
	}

	public void printImage(int[][] image) {

		System.out.print("   ");
		for (int i = 0; i < image.length; i++) {
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.print("   ");
		for (int i = 0; i < image.length; i++) {
			System.out.print("--");
		}
		System.out.println();
		for (int i = 0; i < image.length; i++) {
			System.out.print(i + "| ");
			for (int j = 0; j < image[i].length; j++) {
				System.out.print(image[i][j] + " ");
			}
			System.out.println();
		}

	}
}

class DSA {
	public static void main(String[] args) {
		int[][] image = { { 1, 1, 1, 0, 0 }, { 1, 1, 1, 0, 0 }, { 1, 1, 0, 0, 0 }, { 0, 0, 0, 1, 1 },
				{ 0, 0, 0, 1, 1 } };
		ImageGrid ig = new ImageGrid();
		System.out.println("ORIGINAL IMAGE");
		ig.printImage(image);

		System.out.println("FLOODFILL IMAGE");
		ig.floodFill(image, 3, 3, 3);
		ig.printImage(image);
	}
}



*/
