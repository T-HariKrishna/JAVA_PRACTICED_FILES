
/*
public class PratternPractice0 {
public static void main(String[] args) {
		char a='A';
		for (int i=1;i<=5;i++)
		{
			for  (int j=1;j<=i;j++)
			{
				System.out.print(a);
				
			}
			System.out.println();
			a++;}
		}
}
OUTPUT
A
BB
CCC
DDDD
EEEEE
*/
/*
public class PratternPractice0 {
public static void main(String[] args) {
	
		for (int i=1;i<=5;i++)
		{
			char a='A';
			for  (int j=1;j<=i;j++)
			{
				System.out.print(a);
				a++;
			}
			System.out.println();
			}
		}
}
OUTPUT
A
AB
ABC
ABCD
ABCDE
*/

/*public class PratternPractice0 {
public static void main(String[] args) {
	char a='A';
		for (int i=1;i<=5;i++)
		{	
				if (i%2==0)
				{ 
					char chRev =(char)(a+i-1);
					for (int j=1;j<=i;j++)
				{
					
					System.out.print(chRev--);
					a++;
				}
				}
				else
				{
					for (int j=1;j<=i;j++)
					{
					System.out.print(a++);
					}
					}
			System.out.println();
			
		}			
}}
OUTPUT
A
CB
DEF
JIHG
KLMNO
*/
/*//hollow square
import java.util.Scanner;
public class PratternPractice0 
{
public static void main(String[] args)
{
Scanner scan =new Scanner(System.in);
System.out.println("Enter a number: ");
int n = scan.nextInt();
	for (int i=1;i<=n;i++)
	{
		for (int j=1;j<=n;j++)
		{
			if(i==1||j==1||i==n||j==n)
			{
				System.out.print("* ");	
			}
			else
			{
				System.out.print("  ");
			}
		}
		System.out.println();		
	}
scan.close();
}
}
*/
/*
public class PratternPractice0 
{
public static void main(String[] args)
{
	int m=1;
	for(int i=1;i<=5;i++)
	{
		for(int j=1;j<=5;j++)
		{
			if (m<=9)
			{
				System.out.print(0);
			}
			System.out.print(m++ +" ");
		}
		System.out.println();
		}	
}
}
OUTPUT
01 02 03 04 05 
06 07 08 09 10 
11 12 13 14 15 
16 17 18 19 20 
21 22 23 24 25 
*/
/* (I*J)
public class PratternPractice0 
{
public static void main(String[] args)
{
	for(int i=1;i<=5;i++)
	{
		for(int j=1;j<=5;j++)
		{
			if ((i*j)<=9)
			{
				System.out.print(0); 
			}
			System.out.print(i*j+" ");
		}
		System.out.println();
		}	
}
}
*/
/*  I+J+1
public class PratternPractice0 
{
public static void main(String[] args)
{
	for(int i=0;i<5;i++)
	{
		for(int j=0;j<5;j++)
		{
			if ((i+j+1)<=9)
			{
				System.out.print(0);
			}
			System.out.print(i+j+1 +" ");
		}
		System.out.println();
		}	
}
}
*/
/* |_ or _|triangle 
public class PratternPractice0 
{
public static void main(String[] args)
{
	for (int i=1;i<6;i++)
	{
		for (int j=1;j<=5-i;j++)
		{
			System.out.print(" ");
		}
		for (int j=1;j<=i;j++)
		{
			System.out.print("* ");
		}
		System.out.println();
		}
}
}
*/
/*used for three programs of hollow |_ or _| or /_\ triangles by adding or removing  spaces
public class PratternPractice0 
//
{
public static void main(String[] args)
{
	for (int i=1;i<=5;i++)
	{
		for (int j=1;j<=5-i;j++)
		{
			System.out.print(" ");
		}
		for (int k=1;k<=i;k++)
		{
			if (k==1 || i==5||k==i)
			{
				System.out.print("* ");
			}
			else
			{
				System.out.print("  ");
			}
		}
		System.out.println();
		}
}
}
*/
/*
//By  using no's:- three pattern programs of hollow |_ or _| or /_\ triangles by adding or removing  spaces
public class PratternPractice0
{
	public static void main(String [] args)
	{
		for (int i=1;i<=5;i++)
		{
			for (int k=1;k<=5-i;k++)
			{
				System.out.print(" ");
			}
			for (int j=1;j<=i;j++)
			{
				if(j==1||j==i||i==5)
				{
					System.out.print(j+" ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
*/
/*
public class PratternPractice0
{
	public static void main(String[] args)
	{
		for (int i=1;i<=5;i++)
		{
			int m=i;
			for (int j=1;j<=5-i+1;j++)
			{
				if (i==1||j==1||j==5-i+1)
				{
					System.out.print(m++);
				}
				else
				{
					System.out.print(" ");
				}
			}
		System.out.println();
		}
	}
}
12345
2  3
3 4
45
5
*/
/*
//BASED ON odd number (2*i)-1
public class PratternPractice0
{
	public static void main(String[] args)
	{
		for (int i=1;i<=5;i++)
		{
			for (int j=1;j<=(2*i)-1;j++)
					{
						System.out.print(j+" ");
					}
			System.out.println();
		}
}
}
*/
/*
public class PratternPractice0
{
	public static void main(String[] args)
	{
		for (int i=1;i<=5;i++)
		{
			int m=1;
			for (int j=1;j<=(2*i)-1;j++)
					{
						if (j<i)
						{
							System.out.print(m++);
						}
						else
						{
							System.out.print(m--);
						}
					}
			System.out.println();
		}
}
}
1
121
12321
1234321
123454321
*/
/*
public class PratternPractice0
{
	public static void main(String[] args)
	{
	   for (int i=1;i<=5;i++)
	   {
		   if (i%2==0)
		   {
			   System.out.print(i+1);  
		   }
		   for (int j=1;j<=5;j++)
		   {
			   System.out.print(i); 
		   }
			   if (i%2!=0)
			   {
				   System.out.print(i+1);  
			   }
		   System.out.println();
	   }
	}
}
OUTPUT
111112
322222
333334
544444
555556
*/
/*
//sum of 'n' natural numbers we get this pattern 
public class PratternPractice0
{
	public static void main(String[] args)
	{
		for (int i=1;i<=5;i++)
		{
			int m=(i*(i+1)/2);
			for (int j=1;j<=i;j++)
			{
				System.out.print(m-- +" ");
			}
			System.out.println();}
	}
}
OUTPUT
1 
3 2 
6 5 4 
10 9 8 7 
15 14 13 12 11 
*/
/*
public class PratternPractice
{
	public static void main(String[] args)
	{
		for (int i=1;i<=5;i++)
		{
			int m=(i*(i+1)/2);
			
			for (int j=1;j<=i;j++)
			{
				System.out.print(m-- +" ");
				if (j<i)
				{
					System.out.print("* ");
				}
			}
			System.out.println();}
	}
}
//OUTPUT
//1 
//3 * 2 
//6 * 5 * 4 
//10 * 9 * 8 * 7 
//15 * 14 * 13 * 12 * 11


*/


/*
public class PratternPractice0
{
	public static void main(String[] args)
	{
		int n=3;
		for (int i=1;i<=n;i++)
		{
			
			for (int j=1;j<=n;j++)
			{
				for (int k=1;k<=i;k++)
				{
					System.out.print(j+" ");
				}
			}
			System.out.println();
		}
	}
}
OUTPUT
1 2 3 
1 1 2 2 3 3 
1 1 1 2 2 2 3 3 3 
*/
/*
public class PratternPractice0
{
	public static void main(String[] args)
	{
		int n=3;
		for (int i=1;i<=n;i++)
		{
			
			for (int j=1;j<=i;j++)
			{
				for (int k=1;k<=n;k++)
				{
					System.out.print(k+" ");
				}
			}
			System.out.println();
		}
	}
}
OUTPUT
1 2 3 
1 2 3 1 2 3 
1 2 3 1 2 3 1 2 3 
*/
/*
import java.util.Scanner;
public class PratternPractice0
{
	public static void main(String[] args)
	{
		Scanner scan =new Scanner(System.in);
		int n=scan.nextInt();
		System.out.println(" enter");
		
		for (int i=1;i<=n;i++)
		{
			for (int j=1;j<=n;j++)
			{
				for (int k=1;k<=i;k++)
					System.out.print(j);
			}
			System.out.println();
		}
	scan.close();
	}
}
*/
/*
public class PratternPractice0
{
	public static void main(String[] args)
	{
		int n=3;
		for (int i =0;i<n;i++)
		{
			for (int j=0;j<n;j++)
			{
				if  (i==0||j==0||i==n-1||j==n-1)
				{
					if(i==0 && j==0|| i==n-1&&j==n-1||j==0&&i==n-1||j==n-1&&i==0)
					
					{
						System.out.print("-"+" ");
					}
					else
					{
						System.out.print("*"+" ");
					}
					
				}
				else 
				{
					System.out.print("-"+" ");
				}
				
				}
		System.out.println();
		}
	}
}
*/


/*
public class PratternPractice0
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

