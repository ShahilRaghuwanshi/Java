package OOPs.Constructor.Example_4;

public class FanApp {
	public static void main(String[] args) {
		Fan fan = new Fan();
		System.out.println(fan.no_of_wings + " " + fan.brand + fan.color);
		
		Fan fan1 = new Fan(3);
		System.out.println(fan1.no_of_wings + " " + fan1.brand + " " + fan1.color);
		
		Fan fan2 = new Fan("Crompton", 4);
		System.out.println(fan2.no_of_wings + " " + fan2.brand + " " + fan2.color);
		
		Fan fan3 = new Fan("Geen", 4, "Usha");
		System.out.println(fan3.no_of_wings + " " + fan3.brand + " " + fan3.color);
	}
}
