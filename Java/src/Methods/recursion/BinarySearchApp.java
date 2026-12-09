package Methods.recursion;

import java.util.Scanner;

public class BinarySearchApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();	
		int[] arr = new int[n];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		BinarySearch bs = new BinarySearch();
		int res = bs.binarySearch(arr, 0, arr.length - 1, target);
		System.out.println(res);
	}
}
