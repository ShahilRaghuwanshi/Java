package OOPs.Constructor.Example_7_ShadowingProblem;

public class Student {
	String name;
	int id;
	int age;
	
	public Student(String a, int b, int c) {
		//Shadowing Problem:
		name = a;
		id = b;
		age = c;
	}
}
