package methodoverloading;

public class CarModel {
	
	void car()
	{
		System.out.println("HI I AM KIA");
	}
	
	public static void main(String[] args) 
	{
		CarModel  N= new CarModel();
		 N.car();
		 N.car("NEW SERIES");
		 N.car(2);

	}
	void car(int s)
	{
		System.out.println("HI I AM SANTRO  "+s);
	}
	
	void car(String p)
	{
		System.out.println("HI I AM SWIFT -"+p);
	}

}
