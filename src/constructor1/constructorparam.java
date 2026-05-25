package constructor1;

public class constructorparam {
	
	constructorparam(String S)
	{
		System.out.println("I am pink colour---"+S);
	}
	 
	constructorparam(int x,String P)
		{
			System.out.println("I am red colour"+P  +"my Id is---"+x);
		}
		

	public static void main(String[] args)
 
	 {
		new constructorparam("rose");
		new constructorparam(7,"teddy");
		
		
		
	}

}
