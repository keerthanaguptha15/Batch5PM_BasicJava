package examstrial;

public class Discount extends Product{
    double discount; Double discountprice; Double finalprice;
  public  Discount(double discount)
    {    
    	super("Nokia",5000);
    	 super.price=price;
    	 this.discount=discount;         
         System.out.println("original price"+price);
         discountprice=(price*discount)/100;
        System.out.println("discount amount"+discountprice);
        finalprice=price-discountprice;
         System.out.println("After discount "+finalprice);
      
    }
	public static void main(String[] args) 
	{
	System.out.println("percentage of discount");
	 new Discount(10);
	}

}
