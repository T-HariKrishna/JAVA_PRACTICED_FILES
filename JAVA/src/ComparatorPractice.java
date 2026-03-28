
//apple //pear //banana //orange import java.util.Arrays; import


import java.util.*;
import java.util.Comparator;
import java.util.Scanner;

class ComparatorPractice {
	public static void main(String[] args) { Scanner scan = new
  Scanner(System.in); System.out.println("Enter the number of fruits");
  
  int n=scan.nextInt(); String[] a=new String[n];
  System.out.println("Enter  fruit names"); for(int i=0;i<a.length;i++) {
  a[i]=scan.next(); }
  
//  uses timSort algorithm to sort the integers
  Arrays.sort(a,new
  Comparator<String>(){ //sort(T[] a, Comparator<? super T> c)

	@Override
	public int compare(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return Integer.compare(s1.length(), s2.length());
		} else {
			return s1.compareTo(s2);
		}
	}

	});

	for(

	int i = 0;i<a.length;i++)
	{ System.out.println(a[i]); }
}}
