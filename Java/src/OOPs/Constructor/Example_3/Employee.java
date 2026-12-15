package OOPs.Constructor.Example_3;

public class Employee {
	int id;
	String name;
	
	//Constructor's
	public Employee(int a, String b) {
		id = a;
		name = b;
	}
	
	public Employee() {
		
	}
	
	//getter
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
}
