package OOPs.Constructor.Example_3;

public class EmployeeApp {
	public static void main(String[] args) {
		Employee e1 = new Employee(10, "Sindhu");
		System.out.println(e1.getId() + " " + e1.getName());
		
		Employee e2 = new Employee();
		System.out.println(e2.getId() + " " + e2.getName());
}
}
