package OOPs.Constructor.Example_7_ShadowingProblem.Solution;

public class Student {
	String name;
	int id;
	int age;
	
	public Student(String a, int b, int c) {
		//Shadowing Problem Solution:
		this.name = a;
		this.id = b;
		this.age = c;
	}
}

