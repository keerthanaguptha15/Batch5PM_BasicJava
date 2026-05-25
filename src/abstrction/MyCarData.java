package abstrction;

public class MyCarData extends CarData{


	public static void main(String[] args) {
		MyCarData S=new MyCarData();
		S.tyres();
		S.carname();
		S.carcolour();
		S.carfuel();
	}
	   void carname()
	   {
		   System.out.println("I choose this XUV car");
	   }
	   void carcolour()
	   {
		   System.out.println("I choose this red colour car");
	   }
	   void carfuel()
	   {
		   System.out.println("petrol based car");
	   }
}

    