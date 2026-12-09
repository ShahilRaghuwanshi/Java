package Methods.Method_Overloading;

public class CalculatorApp {

	public static void main(String[] args) {
		Calculator c = new Calculator();
		int res = c.add(10, 20);
		System.out.println(res);
		float res1 = c.add(10, 20.0f);
		System.out.println(res1);
		int res2 = c.add(10, 20, 30);
		System.out.println(res2);
	}
}
