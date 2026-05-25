package inheritWithout;

public class mainStation {
	

	public static void main(String[] args) 
	{
		System.out.println("----Station A----");
		StationA A = new StationA();
		//A.arrivalData();
		A.Id =123;
		A.Destination="Pune";
		A.platformnnum=8;
		A.arrivalData();
		
		System.out.println("----Station B----");
		stationB B = new stationB();
		//A.arrivalData();
		B.Id =563;
		B.Destination="bombay";
		B.platformnnum=3;
		B.arrivalData();
	
	}

}
