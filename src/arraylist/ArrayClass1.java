package arraylist;

import java.util.ArrayList;

public class ArrayClass1 {

	public static void main(String[] args)
	{
	ArrayList A=new ArrayList();
	
	 A.add("good");
	 A.add(1234);
	 A.add("raj");
	 A.add(true);
	 A.add(768);
	 A.add("good");
	 A.add(true);
	 A.add("hello");
	 A.add(632L);
	 A.add(54355F);
		System.out.println(A);
		System.out.println(A.indexOf(true));
		System.out.println(A.lastIndexOf(true));
		
		System.out.println(A.get(4)); // to know the value by using index
		System.out.println("To know the number of elements ="+A.size());
		
	//	for(int u=0;u<A.size();u++)
		//{
			//System.out.println(A.get(u));
			//
	//	}
		ArrayList B=new ArrayList();
		
		 B.add("good");
		 B.add(1234);
		 B.add("raj");
		 B.add(true);
		 B.add(768);
		 B.add("good");
		 B.add(true);
		 B.add("hello");
		 B.add(632L);
		 B.add(54355F);
			System.out.println(B);
			System.out.println(A.equals(B));
			System.out.println(A.remove(5));
			System.out.println(A);
			A.remove("good");
			System.out.println(A);
			//A.removeAll(A);
		//	A.clear();
			//System.out.println(A);
		//	System.out.println(A.isEmpty());
			
			System.out.println(A.contains(632L));
		
	
	
	}
	  

}
