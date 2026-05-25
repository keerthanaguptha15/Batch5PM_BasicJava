package arraycollec;

public class RevArray {
	public static void main(String[] args) {

	int[] arr = {12,5,8,4,2,};
	for(int p=0;p<arr.length;p++)
	{
		System.out.println(arr[p]);
	}
	
	System.out.println("After reversing array");
	
		for(int q=arr.length-1;q>=0;q--)
		{
			System.out.println(arr[q]);
		}
	
}
}