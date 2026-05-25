package arraycollec;

public class Arraymuldim {
	
	public static void main(String[] args)
	{
		int[][] marks=new int[2][5];
		marks[0][0]=78;
		marks[0][1]=34;
		marks[0][2]=56;
		marks[0][3]=77;
		marks[1][1]=98;
		marks[1][2]=12;
		marks[1][3]=67;
		
		 for(int m=0;m<marks.length;m++)
		 {
			 for(int n=0;n<5;n++)
			 {
				 System.out.print(marks[m][n]+"   ");
			 }
			 System.out.println("        ");
			 
		 }
		
	}

}
