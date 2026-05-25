package arraycollec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ShuffleArray {
	public static void main(String[] args)
	{
		ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(1,5,6,8,9,4));
		
		Collections.shuffle(arr);
	
		System.out.println(arr);
		
		
	}

}
