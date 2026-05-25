package arraycollec;

public class Secondsmallnum {

	public static void main(String[] args) {

	 int[] arr = {5,7,2,3,9};
	 
	
	 for(int p=0;p<arr.length;p++)
	 {
		 for(int q=p+1;q<arr.length;q++)
		 {
			 if(arr[p]>arr[q])
			 {
				 int temp = arr[p];
				 arr[p]=arr[q];
				 arr[q]=temp;
			 }
			 }
		 }
	 System.out.println(" elements");
	 for(int p=0;p<arr.length;p++)
	 {
		 System.out.print( arr[p] +" ");

	 }
	 System.out.println(" second smallest element is"+arr[1]);

}
}package arraycollec;

public class Secondsmallnum {

	public static void main(String[] args) {

	 int[] arr = {5,7,2,3,9};
	 
	
	 for(int p=0;p<arr.length;p++)
	 {
		 for(int q=p+1;q<arr.length;q++)
		 {
			 if(arr[p]>arr[q])
			 {
				 int temp = arr[p];
				 arr[p]=arr[q];
				 arr[q]=temp;
			 }
			 }
		 }
	 System.out.println(" elements");
	 for(int p=0;p<arr.length;p++)
	 {
		 System.out.print( arr[p] +" ");

	 }
	 System.out.println(" second smallest element is"+arr[1]);

}
}