

/* 
//SUDOKU practiced  [ 9x9 matrix]
class Algorithms{
	
	static int N=9;
	static boolean solveSudoku(int[][] grid,int row,int col) {
		if(row==N-1 && col==N) {
			return true; 
		}
		
		if(col==N) {
			row++;
			col=0;
		}
		
		if(grid[row][col]!=0) {
			return solveSudoku(grid,row,col+1);
		}
		for(int num=1;num<=9;num++) {
			if(isSafe(grid,row,col,num)) {
				grid[row][col]=num;
				if(solveSudoku(grid,row,col+1)) {
					return true; 
				}
			}
			grid[row][col]=0;
		}
		return false;
	}
	
	static boolean isSafe(int[][] grid,int row,int col,int num) {
		for (int i = 0; i <N; i++) {
			if(grid[row][i]==num) {
				return false;
			}
		}
		
		for (int i = 0; i <N; i++) {
			if(grid[i][col]==num) {
				return false;
			}
		}
		
		//int stRow=row-row%3,stCol=col-col%3;
		int stRow=(row/3)*3,stCol=(col/3)*3;// NOt This b/c of BODMAS rule int stRow=row/9,stCol=col/9;
		
		for (int i = 0; i <3; i++) {
			for (int j = 0; j < 3; j++) {
				if(grid[i+stRow][j+stCol]==num) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	static void print(int[][] grid)
    {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(grid[i][j] + " ");
            System.out.println();
        }
    }
	
	 public static void main(String[] args)
	    {
	        int grid[][] = { { 0, 0, 0, 0, 0, 0 , 0, 0,0 },
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0},
	        		{ 0, 0, 0, 0, 0, 0 , 0, 0 ,0}};

	        if (solveSudoku(grid, 0, 0))
	            print(grid);
	        else
	            System.out.println("No Solution exists");
	    }
}
*/


/*
//SUDOKU practiced  [ 4x4 matrix]
class Algorithms{
	
	static int N=4;
	static boolean solveSudoku(int[][] grid,int row,int col) {
		if(row==N-1 && col==N) {
			return true; 
		}
		
		if(col==N) {
			return solveSudoku(grid,row+1,0);
		}
		
		if(grid[row][col]!=0) {
			return solveSudoku(grid,row,col+1);
		}
		for(int num=1;num<=4;num++) {
			if(isSafe(grid,row,col,num)) {
				grid[row][col]=num;
				if(solveSudoku(grid,row,col+1)) {
					return true; 
				}
			}
			grid[row][col]=0;
		}
		return false;
	}
	
	static boolean isSafe(int[][] grid,int row,int col,int num) {
		for (int i = 0; i <N; i++) {//col check
			if(grid[row][i]==num) {
				return false;
			}
		}
		
		for (int i = 0; i <N; i++) {//row check
			if(grid[i][col]==num) {
				return false;
			}
		}
		
		int stRow=row-row%2,stCol=col-col%2;
		//int stRow=row/2*2,stCol=col/2*2;
		
		for (int i = 0; i <2; i++) {
			for (int j = 0; j < 2; j++) {
				if(grid[i+stRow][j+stCol]==num) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	static void print(int[][] grid)
    {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(grid[i][j] + " ");
            System.out.println();
        }
    }
	
	 public static void main(String[] args)
	    {
	        int grid[][] = {{2, 0, 0, 1},
	        		{0, 1, 0, 0},
	        		{0, 2, 1, 0},
	        		{1, 0, 0, 2}



};

	        if (solveSudoku(grid, 0, 0))
	            print(grid);
	        else
	            System.out.println("No Solution exists");
	    }
}

*/


/*
//DualPivotQuicksort O(logn) in all cases
import java.util.Arrays;

public class DualPivotQuicksort {

    public static void dualPivotQuicksort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        dualPivotSort(array, 0, array.length - 1);
    }

    private static void dualPivotSort(int[] array, int low, int high) {
        if (low < high) {
            if (array[low] > array[high]) {
                swap(array, low, high);
            }
            int pivot1 = array[low];
            int pivot2 = array[high];
            int i = low + 1, j = high - 1, k = low + 1;

            while (k <= j) {
                if (array[k] < pivot1) {
                    swap(array, i++, k++);
                } else if (array[k] >= pivot2) {
                    while (k <= j && array[j] > pivot2) {
                        j--;
                    }
                    swap(array, k, j--);
                } else {
                    k++;
                }
            }
            swap(array, low, --i);
            swap(array, high, ++j);

            dualPivotSort(array, low, i - 1);
            dualPivotSort(array, i + 1, j - 1);
            dualPivotSort(array, j + 1, high);
        }
    }

    private static void swap(int[] array, int a, int b) {
        int temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }

    public static void main(String[] args) {
        int[] array = {3, 6, 8, 10, 1, 2, 1};
        System.out.println("Original array: " + Arrays.toString(array));
        dualPivotQuicksort(array);
        System.out.println("Sorted array: " + Arrays.toString(array));
    }
}


*/

/*
//Quick sort

public class Algorithms {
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



/*
//merge sort algorithm
class Algorithms {

    // Method to sort an array using merge sort
    public static void mergeSort(int[] array) {
        if (array.length < 2) {
            return; // Base case: array is already sorted
        }
        
        // Find the middle point of the array
        int mid = array.length / 2;
        
        // Split the array into two halves
        int[] leftHalf = new int[mid];
        int[] rightHalf = new int[array.length - mid];
        
        // Copy data to temporary arrays
        for (int i = 0; i < mid; i++) {
            leftHalf[i] = array[i];
        }
        for (int i = mid; i < array.length; i++) {
            rightHalf[i - mid] = array[i];
        }
        
        // Recursively sort the two halves
        mergeSort(leftHalf);
        mergeSort(rightHalf);
        
        // Merge the sorted halves
        merge(array, leftHalf, rightHalf);
    }

    // Method to merge two sorted subarrays into a single sorted array
    private static void merge(int[] array, int[] leftHalf, int[] rightHalf) {
        int leftSize = leftHalf.length;
        int rightSize = rightHalf.length;
        
        int leftIndex = 0, rightIndex = 0, arrayIndex = 0;
        
        // Merge the two halves while comparing elements
        while (leftIndex < leftSize && rightIndex < rightSize) {
            if (leftHalf[leftIndex] <= rightHalf[rightIndex]) {
                array[arrayIndex++] = leftHalf[leftIndex++];
            } else {
                array[arrayIndex++] = rightHalf[rightIndex++];
            }
        }
        
        // Copy the remaining elements of leftHalf, if any
        while (leftIndex < leftSize) {
            array[arrayIndex++] = leftHalf[leftIndex++];
        }
        
        // Copy the remaining elements of rightHalf, if any
        while (rightIndex < rightSize) {
            array[arrayIndex++] = rightHalf[rightIndex++];
        }
    }

    // Main method to test the merge sort
    public static void main(String[] args) {
        int[] array = {38, 27, 43, 3, 9};
        System.out.println("Given array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
        mergeSort(array);
        
        System.out.println("Sorted array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
*/


/*
//Heap Sort

import java.util.Arrays;

class Algorithms {
  
    
    // Main function to do heap sort
    static void heapSort(int arr[]) {
        int n = arr.length;

        // Build heap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {

            // Move current root to end
            int temp = arr[0]; 
            arr[0] = arr[i];
            arr[i] = temp;

            // Call max heapify on the reduced heap
            heapify(arr, i, 0);
        }
    }
    
    // To heapify a subtree rooted with node i
    // which is an index in arr[].
    static void heapify(int arr[], int n, int i) {

        // Initialize largest as root
        int largest = i; 

        // left index = 2*i + 1
        int l = 2 * i + 1; 

        // right index = 2*i + 2
        int r = 2 * i + 2;

        // If left child is larger than root
        if (l < n && arr[l] > arr[largest]) {
            largest = l;
        }

        // If right child is larger than largest so far
        if (r < n && arr[r] > arr[largest]) {
            largest = r;
        }

        // If largest is not root
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // Recursively heapify the affected sub-tree
            heapify(arr, n, largest);
        }
    }

    // A utility function to print array of size n
    static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Driver's code
    public static void main(String args[]) {
        int arr[] = {9, 4, 3, 8, 10, 2, 5}; 
        heapSort(arr);
        System.out.println("Sorted array is ");
        printArray(arr);
    }
}

*/


/*
//Greedy Algorithm
// to give certain amount in  minimum coins of the array 
import java.util.Arrays;
public class Algorithms {
	static int  minCoins(int[] coins,int amount)
	{
		int res=0;
		Arrays.sort(coins);
		for (int i = coins.length-1; i >=0; i--) {
			if(coins[i]<=amount) {
				int x=amount/coins[i];
				res=res+x;
				amount=amount-x*coins[i];
			}
	
			if(amount==0)
			{
				break;
			}
		}
		return res;
		
	}
	public static void main(String[] args) {
		int[] coins= {5,10,2,1};
		int amount=57;
		System.out.println(minCoins(coins,amount));

	}

}
*/



////SUDOKU
//public class Algorithms {
//
//    // N is the size of the 2D matrix   N*N
//    static int N = 9;
//
//    /* Takes a partially filled-in grid and attempts
//    to assign values to all unassigned locations in
//    such a way to meet the requirements for
//    Sudoku solution (non-duplication across rows,
//    columns, and boxes) */
//    static boolean solveSudoku(int grid[][], int row,
//                               int col)
//    {
//
//        /*if we have reached the 8th
//           row and 9th column (0
//           indexed matrix) ,
//           we are returning true to avoid further
//           backtracking       */
//        if (row == N - 1 && col == N)
//            return true;
//
//        // Check if column value  becomes 9 ,
//        // we move to next row
//        // and column start from 0
//        if (col == N) {
//            row++;
//            col = 0;
//        }
//
//        // Check if the current position
//        // of the grid already
//        // contains value >0, we iterate
//        // for next column
//        if (grid[row][col] != 0)
//            return solveSudoku(grid, row, col + 1);
//
//        for (int num = 1; num < 10; num++) {
//
//            // Check if it is safe to place
//            // the num (1-9)  in the
//            // given row ,col ->we move to next column
//            if (isSafe(grid, row, col, num)) {
//
//                /*  assigning the num in the current
//                (row,col)  position of the grid and
//                assuming our assigned num in the position
//                is correct */
//                grid[row][col] = num;
//
//                // Checking for next
//                // possibility with next column
//                if (solveSudoku(grid, row, col + 1))
//                    return true;
//            }
//            /* removing the assigned num , since our
//               assumption was wrong , and we go for next
//               assumption with diff num value   */
//            grid[row][col] = 0;
//        }
//        return false;
//    }
//
//    /* A utility function to print grid */
//    static void print(int[][] grid)
//    {
//        for (int i = 0; i < N; i++) {
//            for (int j = 0; j < N; j++)
//                System.out.print(grid[i][j] + " ");
//            System.out.println();
//        }
//    }
//
//    // Check whether it will be legal
//    // to assign num to the
//    // given row, col
//    static boolean isSafe(int[][] grid, int row, int col,
//                          int num)
//    {
//
//        // Check if we find the same num
//        // in the similar row , we
//        // return false
//        for (int x = 0; x <= 8; x++)
//            if (grid[row][x] == num)
//                return false;
//
//        // Check if we find the same num
//        // in the similar column ,
//        // we return false
//        for (int x = 0; x <= 8; x++)
//            if (grid[x][col] == num)
//                return false;
//
//        // Check if we find the same num
//        // in the particular 3*3
//        // matrix, we return false
//        int startRow = row - row % 3, startCol
//                                      = col - col % 3;
//        for (int i = 0; i < 3; i++)
//            for (int j = 0; j < 3; j++)
//                if (grid[i + startRow][j + startCol] == num)
//                    return false;
//
//        return true;
//    }
// 
//    // Driver Code
//    public static void main(String[] args)
//    {
//        int grid[][] = {{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 },
//        		{ 0, 0, 0, 0, 0, 0, 0, 0, 0 } };
//
//        if (solveSudoku(grid, 0, 0))
//            print(grid);
//        else
//            System.out.println("No Solution exists");
//    }
//    // This is code is contributed by Pradeep Mondal P
//}


/*

//Quick Select Algorithm
import java.util.Random;

public class Algorithms {

    // Method to perform the partitioning
    private static int partition(int[] arr, int left, int right, int pivotIndex) {
        int pivotValue = arr[pivotIndex];
        // Move pivot to the end
        swap(arr, pivotIndex, right);
        int storeIndex = left;

        // Compare each element with the pivot
        for (int i = left; i < right; i++) {
            if (arr[i] < pivotValue) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }
        // Move pivot to its final place
        swap(arr, storeIndex, right);
        return storeIndex; // Return the pivot's final position
    }

    // Method to swap two elements in the array
    private static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    // The main Quickselect function
    public static int quickSelect(int[] arr, int left, int right, int k) {
        if (left == right) {
            return arr[left]; // Only one element
        }

        // Choose a random pivot
        Random rand = new Random();
        int pivotIndex = left + rand.nextInt(right - left + 1);

        // Partition the array around the pivot
        pivotIndex = partition(arr, left, right, pivotIndex);

        // The pivot is in its final sorted position
        if (k == pivotIndex) {
            return arr[k]; // Found the kth smallest element
        } else if (k < pivotIndex) {
            return quickSelect(arr, left, pivotIndex - 1, k); // Search in left
        } else {
            return quickSelect(arr, pivotIndex + 1, right, k); // Search in right
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 6, 2, 7, 5, 1, 4};
        int k = 3; // Find the 3rd smallest element (0-based index)

        int result = quickSelect(arr, 0, arr.length - 1, k);
        System.out.println(k + "rd smallest element is: " + result);
    }
}

*/

/*
//Recursively Finding the Maximum & Minimum
public class Algorithms {
	static int max;
	static int min;
	static void findMax_Min(int[] a,int i,int j) {
		if(i==j) {
			 max=a[i];
			 min=a[i];
		}
		else if(i==j-1) {
			if(a[i]>a[j]) {
				max=a[i];
				min=a[j];
			}
			else {
				max=a[j];
				min=a[i];
			}
		}
		
		else {
			int mid=(i+j)/2;
			findMax_Min(a,i,mid);
			int max_left=max;
			int min_left=min;
			findMax_Min(a,mid+1,j);
			int max_right=max;
			int min_right=min;
			
			max=Math.max(max_left, max_right);
			min=Math.min(min_left, min_right);
		}
		
	}
	
    public static void main(String[] args) {
    	int[] a= {2,3,11,23,4,82};
    	findMax_Min(a,0,a.length-1);
    	System.out.println(max+" "+min);
    }
}


*/




















