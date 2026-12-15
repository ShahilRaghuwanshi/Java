package OOPs.com.kodnest.encapsulation.processofencapsulation;

public class StudentApp {
	
	public static void main(String[] args) {
		Student student = new Student();
		student.setData("Rahul", 44, 22);
		System.out.println(student.getName() + " " + student.getId() + " " + student.getAge());
		 
		
	}
}
