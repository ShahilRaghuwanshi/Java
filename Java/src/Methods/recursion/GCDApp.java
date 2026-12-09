package Methods.recursion;

import java.util.Scanner;

public class GCDApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		
		GCD gcd = new GCD();
		int res = gcd.findGcd(m, n);
		System.out.println("GCD of given two number's " + m + " and " + n + " is: " + res);
	}
}
