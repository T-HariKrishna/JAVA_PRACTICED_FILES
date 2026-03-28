/*
import java.util.Scanner;
class Testprograms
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
         else if (k==0 || res[k-1]!=b[i])
         {
        	 if (k==0 || res[k-1]!=b[j])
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
  scan.close();
  }
}
*/


/*
//BINARY SEARCH
import java.util.Scanner;
public class Testprograms {
	
	static int binarySearch(int[] a,int key)
	{
		int f=0,l=a.length-1,mid=0;
		while(f<=l)
		{
			mid=f+l/2;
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
		Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for (int i=0;i<a.length;i++)
        {
        	a[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        System.out.println(binarySearch(a,key));
	
	}
}
*/

/*
 */
//matrix
 /*
import java.util.Scanner;
public class Testprograms {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		int[][] matrix =new int[3][3];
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

3
3
1 2 3
4 5 6
7 8 9
1 2 3 
6 5 4 
7 8 9 
*/


/*
//greedy algorithm
import java.util.Arrays;
import java.util.Comparator;

public class Testprograms {

    // Activity class to hold start and end times
    static class Activity {
        int start, end;
        
        Activity(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
    
    // Function to perform activity selection
    public static void selectActivities(Activity[] activities) {
        // Sort activities by their finish time
        Arrays.sort(activities, Comparator.comparingInt(a -> a.end));
        
        System.out.println("Selected activities:");
        // The first activity always gets selected
        int lastIndex = 0;
        System.out.println("Activity " + (lastIndex + 1) + " [Start: " + activities[lastIndex].start + ", End: " + activities[lastIndex].end + "]");
        
        // Iterate through the sorted activities and select the non-overlapping ones
        for (int i = 1; i < activities.length; i++) {
            if (activities[i].start >= activities[lastIndex].end) {
                System.out.println("Activity " + (i + 1) + " [Start: " + activities[i].start + ", End: " + activities[i].end + "]");
                lastIndex = i;
            }
        }
    }

    public static void main(String[] args) {
        // Define a list of activities
        Activity[] activities = {
            new Activity(1, 2),
            new Activity(3, 4),
            new Activity(0, 6),
            new Activity(5, 7),
            new Activity(8, 9),
            new Activity(5, 9)
        };
        
        // Call the activity selection function
        selectActivities(activities);
    }
}
*/

/*
public class Testprograms {
    public static void main(String[] args) {
    	byte a=127;
    	a++;
    	System.out.println(a);
    }
}

*/
/*
public class Testprograms {
    public static void main(String[] args) {
    	String s="america";
    	s=s.replace("a","*a");
    	System.out.println(s);
    	
    }
}
*/
/*
//QuickSort
public class Testprograms {

    // Main function to sort an array using QuickSort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition the array
            int pi = partition(arr, low, high);

            // Recursively sort the sub-arrays
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Method to partition the array and return the pivot index
    private static int partition(int[] arr, int low, int high) {
        // Choose the last element as the pivot
        int pivot = arr[high];
        int i = (low - 1); // Index of smaller element

        for (int j = low; j < high; j++) {
            // If the current element is smaller than or equal to the pivot
            if (arr[j] <= pivot) {
                i++; // Increment the index of smaller element

                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Swap the pivot element with the element at i + 1
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // Return the partition index
    }

    // Utility function to print the array
    public static void printArray(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Main method to test the QuickSort algorithm
    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5}; // Example array

       
        // Perform QuickSort
        quickSort(arr, 0, arr.length - 1);

        System.out.println("Sorted array:");
        printArray(arr);
    }
}
*/


/*
//Quicksort
public class Testprograms {
	
	
	static void quickSort(int[] a,int low,int high) {
	
		if(low<high) {
			int pi=partition(a,low,high);
			
			quickSort(a,low,pi-1);
			quickSort(a,pi+1,high);
		}
		
	}
	
	static int  partition(int[] a,int low,int high) {
		int pivot=a[high];
		int i=low-1;
		for (int j = low; j < high; j++) {
			if (a[j]<=pivot) {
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
	
	
	  public static void main(String[] args) {
		  int[] a = {10, 5,7, 8, 9, 1,5, 5};
		  quickSort(a, 0, a.length - 1);
		  for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]+" ");
		}
	  }
}

*/

/*
import java.util.Scanner;

public class Testprograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read input strings
        String str1 = "Programming";
        String str2 = "graming";
        
        // Initialize pointers
        int i = 0, j = 0;
        
        // Iterate over the first string
        while (i < str1.length() && j < str2.length()) {
            // If characters match, move to the next character in str2
            if (str1.charAt(i) == str2.charAt(j)) {
                j++;
            }
            i++;  // Always move to the next character in str1
        }
        
        // Check if we have gone through all of str2
        if (j == str2.length()) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        
        sc.close();
    }
}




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
//21-9-24
public class Testprograms
{
    public static void main(String[] args) 
    {
    	byte a=127;
    	a+=12;
    	System.out.println(a);
    }
}
*/
/*
public class Testprograms
{
	static int a=20;
    public static void main(String[] args) 
    {
    	a=60;
    	System.out.println(a);
    }
    
}
*/

/*
import java.util.*;

public class Testprograms {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();
        int[] lis1 = new int[n];
        for (int i = 0; i < n; i++) {
            lis1[i] = scanner.nextInt();
        }
        
        int[] lis2 = new int[n-1];
        for (int i = 0; i < n-1; i++) {
            lis2[i] = scanner.nextInt();
        }
        
        int[] lis3 = new int[n-2];
        for (int i = 0; i < n-2; i++) {
            lis3[i] = scanner.nextInt();
        }
        
        int a = 0;
        int b = 0;
        
        // Finding the first element in lis1 that is not in lis2
        for (int i = 0; i < lis1.length; i++) {
            boolean found = false;
            for (int j = 0; j < lis2.length; j++) {
                if (lis1[i] == lis2[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                a = lis1[i];
                break;
            }
        }
        
        // Finding the first element in lis2 that is not in lis3
        for (int j = 0; j < lis2.length; j++) {
            boolean found = false;
            for (int k = 0; k < lis3.length; k++) {
                if (lis2[j] == lis3[k]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                b = lis2[j];
                break;
            }
        }
        
        System.out.println(a);
        System.out.println(b);
        
        scanner.close();
    }
}

*/

/*

public class Testprograms
{
    public static void main(String[] args) 
    {
    	int[] a= {1,2,3,4,5,4,3,2,1};
    	int asc_c = 1;  // Counter for ascending sequence
    	int desc_c = 1; // Counter for descending sequence
    	int max_c = 1;  // To store the maximum count

    	for(int i = 1; i < a.length; i++) {
    	    if (a[i] >= a[i-1]) {
    	        asc_c++; // Increment ascending count
    	    } else {
    	        asc_c = 1; // Reset ascending count
    	    }

    	    if (a[i] <= a[i-1]) {
    	        desc_c++; // Increment descending count
    	    } else {
    	        desc_c = 1; // Reset descending count
    	    }

    	    max_c = Math.max(max_c, Math.max(asc_c, desc_c)); // Update max_c with the larger sequence count
    	}

    	System.out.print(max_c);
    }
}


*/
/*

//max element in the sub array size 3

public class Testprograms
{
    public static void main(String[] args) 
    {
    	int[] a= {12,10,9,15,20,10,8};
    	int k=1;
    	int max=0;
    	for (int i = 0; i <=a.length-k; i++) {
    		max=0;
			for (int j = i; j <k+i; j++) {
				if(a[j]>max) {
					max=a[j];
				}
			}
			System.out.println(max);
		}
    	
    }
}

*/





//
//public class Testprograms
//{
//	static void doWork(int n,String s) {
//	
//		if(n>0) {
//			System.out.println(s);
//			return ;
//		}
//		String a="5";
//		String b="6";
//		
//		doWork(n-1,s+a);
//		doWork(n-1,s+b);
//		
//	}
//    public static void main(String[] args) 
//    {
//    	int n=10;String ans="";
//    	doWork(n,ans);
//    }
//}
//


/*

public class Testprograms {
    public static void main(String[] args) {
        // Start the recursion with initial value and count
        generateCombinations("5", 10, 1);
    }

    public static void generateCombinations(String current, int n, int count) {
        // Base case: Stop when count exceeds n
        if (count > n) {
            return;
        }

        // Print the current combination
        System.out.println(count + " -> " + current);

        // Recursive calls with modified current strings
        generateCombinations(current + "5", n, count + 1);
        generateCombinations(current + "6", n, count + 1);
    }
}


*/

/*
//rotate array
public class Testprograms {
     static public  void main (String[] args) {
    	int[] a= {1,2,3,4,5};
    	int k=2;
    	int [] res=new int[a.length];
    	for (int i = 0; i < a.length; i++) {
			res[(i+k)%a.length]=a[i];
		}
    	for (int i = 0; i < res.length; i++) {
			System.out.print(res[i]+" ");
		}
    }
}
*/

/*
//merge two strings alternatively
//abc+xyz=axbycz
public class Testprograms {
     static public  void main (String[] args) {
    	 String s1="hello";
    	 String s2="world";
    	 String temp="";
    	 int i=0;
    	 int j=0;
    	 while(i<s1.length() && j<s2.length()) {
    		 char ch=s1.charAt(i);
    		 temp+=ch;
    		 
    		 char c=s2.charAt(j);
    		 temp+=c;
    		 i++;
    		 j++;
    	 }
    	 
    	 while(i<s1.length()) {
    		 char c=s1.charAt(i);
    		 temp+=c;
    		 i++;
    	 }
    	 while(j<s2.length()) {
    		 char c=s2.charAt(j);
    		 temp+=c;
    		 j++;
    	 }
    	 System.out.println(temp);
     }
}

*/















public class Testprograms {
	
	
	public static void main(String[] args) {
		String s="JAVA";
		s=s.concat("JSHC");
		System.out.println(s);
	}
	
	
	
	
	
	
	
	
}

