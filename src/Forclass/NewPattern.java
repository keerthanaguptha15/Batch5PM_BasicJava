package Forclass;

public class NewPattern {
	public static void main(String[] args)
	{
		for(int m=1;m<=4;m++)
		{
			for(int n=1;n<=9;n++)
			{
				if((m+n)%2==0)
				{
					System.out.print( 1 );
					System.out.print(" ");
				}
				else
				{
					System.out.print( 0 );
					System.out.print(" ");
				}
			}
		
	System.out.println("   ");		
			
			
		}
	}

}
