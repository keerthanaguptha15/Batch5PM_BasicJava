package methodoverloading;

public class nameb extends overrid{

	public static void main(String[] args) 
	{
		nameb s = new nameb();
		 s.name();
		 
			
	}

	void name()
	{
		System.out.println("HI i am child method");
		super.name();
	}

}
