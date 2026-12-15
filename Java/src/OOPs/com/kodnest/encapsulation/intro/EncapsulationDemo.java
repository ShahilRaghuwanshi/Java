package OOPs.com.kodnest.encapsulation.intro;

 class EncapsulationDemo {

	public static void main(String[] args) {
		TextBook textbook = new TextBook();
		//below: giving direct access to outsider
		//anyone can misuse it
		//giving -100 to book page 
		textbook.pageno = -100;
		System.out.println(textbook.pageno);
	}
}
