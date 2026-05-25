package superpackage;

public class Son extends Father {
	
	Son()
	{
		System.out.println("HEllo i am son");
	}
	
	Son(String S)
	{
		//super();
		this();
		System.out.println("HEllo i am parameterised constructor"+S);
	}


	public static void main(String[] args) 
	{
	// new Son();
	new  Son("ram");
	 
	}

}
