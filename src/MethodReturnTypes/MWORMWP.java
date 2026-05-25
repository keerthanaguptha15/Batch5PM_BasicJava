package MethodReturnTypes;

public class MWORMWP {

	
		
         void student(int id,String name,double per,boolean res)
         {
        	 
        	 System.out.println("_______________STUDENT DETAILS____________");
        	 System.out.println("Student ID---NAME----PERCENTAGE-----RESULT--");
        	 System.out.println("student name is--"+name);
        	 System.out.println("Student id --percentage----result--\n"+id +("\n") +per+("\n") +res);
        	
        	 
         }
         
         public static void main(String[] args) 
         {
        	 MWORMWP n= new MWORMWP();
        	 n.student(2346,"ravi",87.5,true);
        	 System.out.println("");
        	 
        	 
        	 
     	
	     }

}
