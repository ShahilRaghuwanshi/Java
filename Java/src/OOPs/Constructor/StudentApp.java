package OOPs.Constructor;

public class StudentApp {

	public static void main(String[] args) {
		Student st = new Student("Sindhu", 22, 24);
		System.out.println(st.getName()+ " " + st.getId() + " " + st.getAge());
	}
}
