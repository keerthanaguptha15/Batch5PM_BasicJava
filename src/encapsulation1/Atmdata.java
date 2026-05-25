package encapsulation1;

public class Atmdata {
	

	public static void main(String[] args)
	{
		Atmowner n=new Atmowner();
		n.setpin(678);
		System.out.println(n.getpin());
		n.setname("srihan");
		System.out.println(n.getname());
		n.setamt(500 );
		System.out.println(n.getamt());
          
	}

}
