package OOPs.Constructor.Example_5;

public class FanApp {
	public static void main(String[] args) {
		Fan fan = new Fan();
		System.out.println(fan.no_of_wings + " " + fan.brand  + " " + fan.color);
		
		Fan fan1 = new Fan(5, "Grey");
		System.out.println(fan1.no_of_wings + " " + fan1.brand + " " + fan1.color);
	}
}
