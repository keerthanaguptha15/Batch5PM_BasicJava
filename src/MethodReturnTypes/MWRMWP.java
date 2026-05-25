package MethodReturnTypes;

public class MWRMWP

  {
       String register(String name,int id,boolean status)
      {
    	  System.out.println("----Student data in register---");
    	  System.out.println("Name--  ID---  Status--\n"+name +("\n") +id+("\n") +status);
    	  return name;
    	  
    	  
    	  
      }
	
	
	
	
	public static void main(String[] args)
	{
		MWRMWP n = new MWRMWP();
		//n.register("raju",45,true);
        System.out.println(n.register("som",34,true));


}
}