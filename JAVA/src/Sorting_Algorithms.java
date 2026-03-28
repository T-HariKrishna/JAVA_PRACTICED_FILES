



public class Sorting_Algorithms {
	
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
//		int n=a.length;
		for (int i = a.length/2-1; i >=0 ; i--) {//a.length/2-1  -> it gives the last root value  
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
			heapify(a, largest, n); //must need also sort the edge case i.e double checks the heapify element is setted properly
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
		printArray(a);
		heapSort(a);
		printArray(a);
	}

}
