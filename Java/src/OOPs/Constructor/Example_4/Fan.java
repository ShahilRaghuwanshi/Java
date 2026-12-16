package OOPs.Constructor.Example_4;

public class Fan {
	int no_of_wings;
	String brand;
	String color;
	
	public Fan() {
		// TODO Auto-generated constructor stub
	}
	
	public Fan(int a) {
		no_of_wings = a;
	}
	
	public Fan(int a, String b) {
		no_of_wings = a;
		color = b;
	}
	
	public Fan(String a, int b) {
		brand = a;
		no_of_wings = b;
	}
	
	public Fan(int a, String b, String c) {
		no_of_wings = a;
		brand = b;
		color = c;
	}
	
	public Fan(String a, int b, String c) {
		
		
	}
}
