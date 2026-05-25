package arraylist;
import java.util.ArrayList;
public class Arrayadddelmod {
	public static void main(String[] args)
	{
		ArrayList A=new ArrayList();	
	 
	  A.add("Icecream");
	  A.add("apple");
	  A.add("mango");
	  A.add("tree");
	  A.add("elephant");
	  A.add("cat");
	 
	 
	   System.out.println(A);		
	   for(int i=0;i<A.size();i++)
	   {
		 char firstChar = Character.toLowerCase(((CharSequence) A).charAt(0)); 
	  if(firstChar=='a'||firstChar=='e'||firstChar=='i'||firstChar=='o'||firstChar=='u')
	  {
		  System.out.println(A);
	  }
}}


}