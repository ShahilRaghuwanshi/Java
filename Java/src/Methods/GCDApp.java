package Methods;

import java.util.Scanner;

public class GCDApp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter two numbers: ");
		int m = sc.nextInt();
		int n = sc.nextInt();
		
		GreatestCommonDivisior gcd = new GreatestCommonDivisior();
		
		int res;
		if(n > m) {
			 res = gcd.findGcd(m, n);
		}else {
			 res = gcd.findGcd(n, m);
		}
		System.out.println("GCD OF TWO NUMBERS " + m + " AND " + n + " IS: " + res);
	}
}
