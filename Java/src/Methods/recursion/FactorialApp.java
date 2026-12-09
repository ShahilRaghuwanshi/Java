package Methods.recursion;

import java.util.Scanner;

public class FactorialApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Factorial factorial = new Factorial();
		int res = factorial.fact(n);
		System.out.println("Factorial of given number " + n + " is: " + res);
	}
}
