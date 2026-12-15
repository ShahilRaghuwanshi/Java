package OOPs.Encapsulation.Example_2;

public class TextBook {
	//important aspect
	private int pageno;
	
	//setter
	public void setpageno(int a) {
		if(a >= 0) pageno = a;
		else System.out.println("Invalid input");
	}
	
	//getter
	public int getpageno() {
		return pageno;
	}
}
