
public class nestedif1 {

	public static void main(String[] args) 
	
	{
		int m=70;
		
		if(m>35 && m<55)
		{
			System.out.println("Student is passes with gradde C");
		}
		
		else if(m>55 && m<70)
		{
			System.out.println("good result GRADE B");
		}
		else if(m>=70 && m<=85)
		{
			System.out.println("good result GRADE A");
		}
		else if(m>=85 && m<95)
		{
			System.out.println("Distinction");
		}
		
		else 
		{
			System.out.println("failed");
		}
		
	}

}
