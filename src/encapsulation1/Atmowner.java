package encapsulation1;

public class Atmowner {
	private int atmpin;
	private String user;
	private int amt;

	public static void main(String[] args)
	{
	
	}
	public void setpin(int userpin)
	{
		atmpin=userpin;
		
	}
    public int getpin()
    {
      return atmpin;	
    }
    public void setname(String uname)
    {
    	 user=uname;
    }
    public String getname()
    {
    	return user;
    }
    
    public void setamt(int cash)
    {
    	 amt=cash;
    }
    public int getamt()
    {
    	return amt;
    }
  
}
