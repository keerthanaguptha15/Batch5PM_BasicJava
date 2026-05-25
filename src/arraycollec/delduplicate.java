package arraycollec;
import java.util.HashSet;
import java.util.Set;

public class delduplicate {
	public static void main(String[] args)
	{
		int[] arr = {1,2,3,3,5,6};
		int j=0;
		int temp[]=new int[arr.length];
		for(int i=0; i<arr.length-1;i++)
		{
			if(arr[i]!=arr[i+1])
			{
				temp[j++]=arr[i];
			}
		}
		temp[j++]=arr[arr.length-1];
		for(int k=0;k<j;k++)
		{
			System.out.println(temp[k]);
		}
		}
		
	}


