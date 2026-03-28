/*
//4
//2
//[1 -3 -4 3]
//User program finished
//NO, class isn't cancel
import java.util.Scanner;
class Arvideopra
{  
 static String giveOutput(int k,int a[])
 {
     int count=0;
     for (int i=0;i<a.length;i++)
     {
         if (a[i]<0)
         {
             count+=1;
         }
     }
     if (count>=k)
     {
         return "NO, class isn't cancel";
     }
     return "YES, class is cancel";
 }
 
 public static void main(String[] args) {
     Scanner scan=new Scanner(System.in);
     int n=scan.nextInt();
     int k=scan.nextInt();
     int[] a=new int[n];
     for (int i =0;i<a.length;i++)
     {
         a[i]=scan.nextInt();
     }
     System.out.println( giveOutput(k,a));
 }
}
*/

/*
//ARRAY ROTATION
import java.util.Scanner;
class Arvideopra
{
 public static void main(String[] args) {
  Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
    int k=scan.nextInt();
    int[] a=new int[n];
    int[] b=new int[n];
     for (int i =0;i<a.length;i++)
     {
         a[i]=scan.nextInt();
     
     }
     for (int i=0;i<a.length;i++)
     {
         b[(i+k)%a.length]=a[i];
     }
     for (int i =0;i<a.length;i++)
     {
         System.out.print(b[i]+" ");
     }    
}
}*/

/*
//count frequency of an array integer
//upto the n values
//n=5 ar={2,2,3,5.6}  o/p-2 --2 is most frequently occur in array
import java.util.Scanner;
class Arvideopra
{
 static int countFrequency(int a[])
 {
     int[] narray =new int[a.length];
     for (int i=0;i<a.length;i++)
     {
         narray[a[i]]++;
     }
     int maxIndex=0,max=-1;
     for (int i=1;i<narray.length;i++)
     {
         if (narray[i]>max)
         {
             max=narray[i];
             maxIndex=i; //index 1-2,2-2 then index 1 will be output(o/p is only one so 1st index is answer)
         }
     }
     return maxIndex;
 }
  public static void main(String[] args) {
  Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
    int[] a=new int[n];
     for (int i =0;i<a.length;i++)
     {
         a[i]=scan.nextInt();
     }
     System.out.println(countFrequency(a));
  }
}
*/


/*
//if a[i]<k add 1
//if a[i]>k add 2
//count total
import java.util.Scanner;
class Arvideopra
{
 static int totalWidth(int k,int a[])
 {
     
     int wc=0;
     for (int i=0;i<a.length;i++)
     {
         if(a[i]>k)
         {
             wc+=2;
         }
         else{
             wc++;
         }
     }
     return wc;

 }
  public static void main(String[] args) {
  Scanner scan=new Scanner(System.in);
    System.out.println("k=");
   int k=scan.nextInt();
  System.out.println("n=");
     int n=scan.nextInt();
    int[] a=new int[n];
    for (int i=0;i<a.length;i++)
    {
     a[i]=scan.nextInt();
    }
     System.out.println(totalWidth(k,a));
}
}
*/



/*
//merging of two sorted arrays
//int a[]={4,5,6,7,8,9}
//int b[]={1,2,3}
//int res =123456789
import java.util.Scanner;
class Arvideopra
{
 static int[] mergeArray(int[] a,int[] b)
 {
     int i=0,j=0,k=0;
     int[] res =new int[a.length+b.length];
     while (i < a.length && j < b.length)
     {
         if (a[i]<b[j])
         {
        	 if (k==0 || res[k-1]!=a[i])
        	 {
             res[k]=a[i];
             k++;
             i++;
        	 }
         }
         else
         {
        	 if (k==0 || res[k-1]!=a[j])
        	 {
             res[k]=b[j];
             k++;
             j++;
        	 }
         }
     }
      while (i < a.length)
      {
    	  if (k==0 || res[k-1]!=a[i])
     	 {
             res[k]=a[i];
             k++;
             i++;
     	 }
      }
      while (i < b.length)
      {
    	  if (k==0 || res[k-1]!=a[j])
     	 {
             res[k]=b[j];
             k++;
             j++; 
     	 }
      }
     return res;
 }
  public static void main(String[] args)
  {
	  Scanner scan=new Scanner(System.in);
   int m= scan.nextInt();
   int n= scan.nextInt();
   scan.close();
  int a[]=new int[m];
  for (int i=0;i<a.length;i++)
  {
      a[i]=scan.nextInt();
  }
  int b[]=new int[n];
  for (int j=0;j<b.length;j++)
  {
      b[j]=scan.nextInt();
  }
  int[] res = mergeArray( a, b);
  for (int k=0;k<res.length;k++)
  {
     System.out.print(res[k]+" ");
  }
  
  }
}
*/

/*
//SORTING ALGORITHM
//1.Bubble Sort   2.Insertion Sort    3.Selection Sort 


//1.Bubble Sort & get 2nd largest number via  sorting array 
import java.util.Scanner;
class Arvideopra
{
 static void bubbleSort(int[] a)
 {
 boolean swapped=false;
 for(int i=0;i<a.length-1;i++)
 {
 swapped=false;
     for (int j=0;j<a.length-i-1;j++)
     {
         if (a[j]>a[j+1])
         {
             int temp=a[j];
             a[j]=a[j+1];
             a[j+1]=temp;
             swapped=true;
         }
     }
     if(!swapped)//if all the elements in the sorted control doent go to j loop so the boolean variable will be false only
     {
     break;
     }
 }

 }
 public static void main(String[] args)
  {
     Scanner scan=new Scanner(System.in);
     int n=scan.nextInt();
     int[] a=new int[n];
     for (int i=0;i<a.length;i++)
     {
         a[i]=scan.nextInt();
     }
     bubbleSort(a);
     for (int i=0;i<a.length;i++)
     {
          System.out.print(a[i]+" ");
     }
     System.out.println();
     System.out.println(a[n-2]+" ");
  }
}
*/


/*
//2.Insertion Sort & get 2nd  largest number via  sorting array 
import java.util.Scanner;
class Arvideopra
{
 static void insertionSort(int[] a)
 {
  int j;
  for ( int i=1;i<a.length;i++)
  {
     j=i-1;
     int key=a[i];
     while(j>=0 && a[j]>key)
     {
         a[j+1]=a[j];
         j--;
     }
     a[j+1]=key;

  }

 }
 public static void main(String[] args)
  {
     Scanner scan=new Scanner(System.in);
     int n=scan.nextInt();
     int[] a=new int[n];
     for (int i=0;i<a.length;i++)
     {
         a[i]=scan.nextInt();
     }
     insertionSort(a);
     for (int i=0;i<a.length;i++)
     {
          System.out.print(a[i]+" ");
     }
      System.out.println();
     System.out.println(a[n-2]+" ");
  }
}
*/



/*
//3.Selection Sort & get 2nd largest number via  sorting array
//In this we fill the sorted number from oth index
//By sssuming 0th is small & check with other indexes if smaller swap the index & values accordingly

import java.util.Scanner;
class Arvideopra
{
 static void selectionSort(int[] a)
 {
     for(int i=0;i<a.length-1;i++)
     { 
         int min_i=i;
         for (int j=i+1;j<a.length;j++)
         {
             if (a[j]<a[min_i])
             {
                 min_i=j;
             }
         }
     int temp=a[i];
     a[i]=a[min_i];
     a[min_i]=temp;
     }
 }
 public static void main(String[] args)
  {
     Scanner scan=new Scanner(System.in);
     int n=scan.nextInt();
     int[] a=new int[n];
     for (int i=0;i<a.length;i++)
     {
         a[i]=scan.nextInt();
     }
     selectionSort(a);
     for (int i=0;i<a.length;i++)
     {
          System.out.print(a[i]+" ");
     }
      System.out.println();
     System.out.println(a[n-2]+" ");
  }
}
*/

/*
//4.itarative FACTORIAl
import java.util.Scanner;
class Arvideopra {
 public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     int n=scan.nextInt();
     int res=1;
     for (int i=1;i<=n;i++)
     {
         res*=i;
         
     }
     System.out.println(res);
 }
}
*/

/*
//5.count no.of digits to a number
import java.util.Scanner;
class Arvideopra {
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
//6.Trailing Zero's for a factorial number
import java.util.Scanner;
class Arvideopra {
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
//7.HCf or gcd
//Gabrial lame
import java.util.Scanner;
class Arvideopra {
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
//8.longest substring without repeating character and count 
import java.util.Scanner;
class Arvideopra {
 public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     String s =scan.next();
     String res="";
     int big_c=0;
     for (int i=0;i<s.length();i++)
     {
         String temp="";
         int count=0;
         for (int j=i;j<s.length();j++)
         {
         	if (temp.indexOf(s.charAt(j))==-1)
         	{
             	temp=temp+s.charAt(j);//if u not store string in temp it can not count properly
             	count++;
         	}
         	else
         	{
             	break;
         	}
         }
         if (temp.length()>res.length() )
         {
             res=temp;
             big_c=count;
         }
        
     }
     System.out.println(res);
     System.out.println(big_c);

}
}

*/

/* 
//9.Lonely Integer
import java.util.Scanner;
class Arvideopra {
 public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     int n =scan.nextInt();
     int[] arr=new int[n];
     int res=0;
     for (int i=0;i<n;i++)
     {
         arr[i]=scan.nextInt();
     }
     
     for (int i=0;i<n;i++)
     {
         res =res^arr[i];
     }
     System.out.println(res);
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