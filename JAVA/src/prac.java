
public class prac {

	static void bubbleSort(int[] a) {
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length - i - 1; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}
		}
	}

	static void insertionSort(int[] a) {
		for (int i = 1; i < a.length; i++) {
			int key = a[i];
			int j = i - 1;
			while (j >= 0 && a[j] > key) {
				a[j + 1] = a[j];
				j--;
			}
			a[j + 1] = key;
		}
	}

	static void selectionSort(int[] a) {
		for (int i = 0; i < a.length - 1; i++) {
			int min_i = i;
			for (int j = i + 1; j < a.length; j++) {
				if (a[j] < a[min_i]) {
					min_i = j;
				}
			}
			int temp = a[min_i];
			a[min_i] = a[i];
			a[i] = temp;
		}
	}

	static void heapSort(int[] a) {
		int n = a.length;
		for (int i = n / 2 - 1; i >= 0; i--) {
			heapify(a, i, n);// array,index,length
		}

		for (int i = n - 1; i >= 0; i--) {
			int temp = a[0];
			a[0] = a[i];
			a[i] = temp;
			heapify(a, 0, i);
		}

	}

	static void heapify(int[] a, int i, int n) {
		int largest = i;
		int left = 2 * i + 1;
		int right = 2 * i + 2;
		if (left < n && a[left] > a[largest]) {
			largest = left;
		}
		if (right < n && a[right] > a[largest]) {
			largest = right;
		}
		if (i != largest) {
			int temp = a[i];
			a[i] = a[largest];
			a[largest] = temp;
			heapify(a, largest, n);
		}

	}

	static void mergeSort(int[] a) {
		if (a.length < 2) {
			return;
		}
		int m = a.length / 2;
		int[] lh = new int[m];
		int[] rh = new int[a.length - m];

		for (int i = 0; i < lh.length; i++) {
			lh[i] = a[i];
		}
		for (int i = m; i < a.length; i++) {
			rh[i-m] = a[i];
		}

		mergeSort(lh);
		mergeSort(rh);

		merge(a, lh, rh);

	}

	static void merge(int[] a, int[] lh, int[] rh) {
		int l_l = lh.length, l_i = 0;
		int r_l = rh.length, a_i = 0, r_i = 0;

		while (l_i < l_l && r_i < r_l) {
			if (lh[l_i]<=rh[r_i]  ) {
				a[a_i++] = lh[l_i++];
			} else {
				a[a_i++] = rh[r_i++];
			}
		}
		while (l_i <l_l ) {

			a[a_i++] = lh[l_i++];
		}

		while ( r_i<r_l ) {

			a[a_i++] = rh[r_i++];
		}
	}

	public static void main(String[] args) {
		int[] a = { 5, 4, 3, 2, 1 };
//		bubbleSort(a);
//		insertionSort(a);
//		selectionSort(a);
//		heapSort(a);
		mergeSort(a);
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}
}
