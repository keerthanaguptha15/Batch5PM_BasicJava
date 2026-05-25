package methodoverloading;

public class Bicycle extends Vechile{
	void SpeedUp(int speed)
		{  
	               speed=speed+10;
			System.out.println(" Bicycle speed increased to "+speed);
			
		}

public static void main(String[] args) 
{
	Bicycle B= new Bicycle ();
	 B.SpeedUp(30);
			
	Car C= new Car();
	 C.SpeedUp(40);
	 
}}
