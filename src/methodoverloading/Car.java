package methodoverloading;
public class Car extends Vechile{

	void SpeedUp(int speed)
		{  
	             super.SpeedUp(speed);
		          speed=speed+10;
			System.out.println(" Car speed increased to "+speed);
			
		}
}