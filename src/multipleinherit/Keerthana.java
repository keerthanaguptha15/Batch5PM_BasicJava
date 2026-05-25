package multipleinherit;

public class Keerthana extends suresh{
	
	void kee()
	{
			 
			 System.out.println("I am  keerthana");
				
		 }
	
	public static void main(String[] args) {
		Keerthana K = new Keerthana();
		K.suresh1();
		//K.ragu1();
		K.ramu();
		K.kee();
			System.out.println("I am  last child: My father is suresh");
		
		
	}

}
