package OOPs.Encapsulation.Example_2;

 class EncapsulationDemo {

	public static void main(String[] args) {
		TextBook textbook = new TextBook();
		//Below two lines is error because page no can't be direct accessed
		//textbook.pageno = -100;
		//System.out.println(textbook.pageno);
		
		//below: not giving direct access to outsider
		textbook.setpageno(-100);
		System.out.println(textbook.getpageno());
	}
}
