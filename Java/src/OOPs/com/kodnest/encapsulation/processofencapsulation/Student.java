package OOPs.com.kodnest.encapsulation.processofencapsulation;

public class Student {
	private String name;
	private int id;
	private int age;
	
	//SETTER
	public void setData(String a, int b, int c) {
		if(a.length() != 0 && b > 0 && c >= 20) {
			name = a;
			id = b;
			age = c;
		}else {
			System.out.println("INVALID INPUT");
		}
	}
	
	//GETTER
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
