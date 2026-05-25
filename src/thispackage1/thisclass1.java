package thispackage1;

public class thisclass1 {
	
	String S="I am rani";
	
	thisclass1(String K)
	 {
		 this();
		 this.principal();
		 System.out.println("Inside the classroom");
	 }
	
	thisclass1()
	{
		System.out.println("name of the student:"+this.S);
		
	}
   
	public static void main(String[] args)
	{
	new thisclass1("Teacher");	
	//	new thisclass1();	

	}
	void principal()
	{
	System.out.println("I am dean");
	}

}
