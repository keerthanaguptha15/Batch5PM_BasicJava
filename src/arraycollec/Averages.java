package arraycollec;

public class Averages {
		  public static void main(String[] args)
		 {
					   double[][] sets =new double[4][2];
		    sets[0][0]=23;
		   sets[0][1]=45;
		   sets[1][0]=13.3;
		   sets[1][1]=67;
		  sets[2][0]=89;
		  sets[2][1]=87;
		  sets[3][0]=56;
		  sets[3][1]=72.1;
		 
		for (int m= 0; m< sets.length; m++) 
		{		 double sum=0;
		 
		 for(int n=0;n<sets[m].length;n++)
		 {
		 sum+=sets[m][n];
		}
	//double sum;
		double average =(sum/2);
		
		System.out.println("average is"+average);
		}
		}
}
