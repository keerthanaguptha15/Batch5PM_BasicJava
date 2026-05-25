package thispackage1;

public class Areas {
	String S="Hello";
	
	Areas()
	{
		this(5,6);
		System.out.println("welcome=="+ this.S);
	}
	Areas(int x,int y)
	{ 
		this(5,6,7);
		System.out.println("The Area of rectangle is :"+(x*y));
	}
	Areas(int m,int n,int p)
	{
		System.out.println("The sum of three numbers are :"+(m+n+p));
	}

	public static void main(String[] args)
	{
		new Areas();
	}
	

}
