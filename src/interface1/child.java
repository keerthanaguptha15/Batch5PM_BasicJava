package interface1;

public class child implements InterfaceA {

	public static void main (String[] args) 
	{
		
			child N = new child();
		N.m1();
		N.m2();
		N.m3(); 
	
	}
 public void m1()
 {
	 System.out.println("I am m1 method interface1 implemented in concrete class");
 }
 public void m2()
 {
	 System.out.println("I am m2 method interface2  in concrete class");
 }
  
 public void m3()
 {
	 System.out.println("I am m3 method interface3  in concrete class");
 }
// public void m4()
 //{
	// System.out.println("I am m4 method interface2  in concrete class");
 //}


 
}
