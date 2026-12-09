package Methods.Method_Overloading;

public class Calculator {

	int add(int a, int b) {
		return a + b;
	}
	
	int add(int x, int y, int z) {
		return x +y +z;
	}
	
	float add(int a, float b) {
		return a + b;
	}
	
	float add(float a, int b) {
		return a + b;
	}
	
	double add(double a, double b) {
		return a + b;
	}
	
	double add(float x, double y) {
		return x + y;
	}
	
	double add(int x, double y) {
		return x + y;
	}
	
	float add(float x, float y, float z) {
		return x + y + z;
	}
	
	double add(double x, double y, double z) {
		return x + y + z;
	}
	
	double add(double x, double y, int z) {
		return x + y + z;
	}
	
	/*
	 * This method is not permitted:
	 * double add(double m, double n, int o) {
			return m + n + o;
	}
	 */
}
