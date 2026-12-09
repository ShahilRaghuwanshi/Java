//Write a java program to find GCD of two numbers
/*
 * Euclidean approach:
 * M		N			rem = M % N
 * 4		8			4	= 4 % 8	
 * 8		4			0	= 8 % 4	
 * 4		0			
 * IF N = 0 Then GCD = M	
 */

package Methods;

public class GreatestCommonDivisior {
	public  int findGcd(int m, int n) {
		while(n != 0) {
			int rem = m % n;
			m = n;
			n = rem;
		}
		return m;
	}
}

