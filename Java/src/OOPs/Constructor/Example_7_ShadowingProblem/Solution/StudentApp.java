package OOPs.Constructor.Example_7_ShadowingProblem.Solution;

public class StudentApp {
	public static void main(String[] args) {
		Student s = new Student("Sindhu", 123, 24);
		System.out.println(s.name + " " + s.id + " " + s.age);
	}
}
