package OOPs.Constructor;

public class Student {

	private String name;
	private int id;
	private int age;
	
	//Constructor
	public Student(String a, int b, int c) {
		name = a;
		id = b;
		age = c;
	}
	
	//getter
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	public int getAge() {
		return age;
	}
	
}
