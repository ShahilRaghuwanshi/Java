package OOPs.Constructor.Example_6;

public class Fan 
{
	int no_of_wings;
	String brand;
	String color;
	
	//2
	public Fan() 
	{
		//3
		this(10);
	}
	
	//4 a = 10
	public Fan(int a) 
	{
		//5
		this(6, "Red");                                
		no_of_wings = a;
	}
	
	//6 a = 6, b = Red
	public Fan(int a, String b)
	{
		//7
		this("Bajaj", 5);
		no_of_wings = a;
		color = b;
	}
	
	//8 a = Bajaj, b = 5
	public Fan(String a, int b) 
	{
		//9
		this(3, "Phillips", "Voilet");
		brand = a;
		no_of_wings = b;
	}
	
	//10 a = 3, b = Phillips, c = Voilet
	public Fan(int a, String b, String c)
	{
		//11
		this("Pink", "Usha", 2);
		no_of_wings = a;
		brand = b;
		color = c;
	}
	
	//12 a = Pink, b = Usha, c = 2
	public Fan(String x, String y, int z) 
	{
		//13
		this("Yellow", 3, "Crompton");
		color = x;
		brand = y;
		no_of_wings = z;	
	}
	
	//14 a = Yellow, b = 3, c = Crompton  
	public Fan(String a, int b, String c) 
	{
		//15
		super();
	}
	
}
