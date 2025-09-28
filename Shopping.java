class Shopping 
{   
	public static String register(String name,int age,long mobNum){
		 System.out.println("Customer Name = "+name);
		 System.out.println("Customer Age = "+age);
		 System.out.println("Customer Mobile Number = "+mobNum);
		      return "Register Successful";
    }
	public static String login(String userId,int passWord){
		 System.out.println("Customer Username = "+userId);
		 System.out.println("Customer Password = "+passWord);
		      return "Login Successful ";
	}
	public static String dashboard(String men,String women,String electric,String kitchan,String sports){
		 System.out.println("MEN Section: "+men);
		 System.out.println("WOMEN Section: "+women);
		 System.out.println("ELECTRONICS Section: "+electric);
		 System.out.println("KITCHAN Section: "+kitchan);
		 System.out.println("SPORTS Section: "+sports);
		      return "Chose Product";
	}
	public static String addtocart(String productName,int productVol,double price){
	String cartinfo =productName+" " +productVol+"pic";
	    System.out.println("ADD PRODUCT: "+cartinfo);
	    System.out.println("Amount: "+price*productVol);
		     return "Purchase Products and Quantity";
	}
	public static void delivery(String address,int pin,String amtPay){
		 System.out.println("Customer Address: "+address);
		 System.out.println("Customer PIN: "+pin);
		 System.out.println("Mode of Payment: "+amtPay);
	}
	public static void main(String[] args) 
	{
		Shopping.register("Chandan Das",25,8457951887l);
		Shopping.login("Chandan@123",202202);
		Shopping.dashboard("T-Shirt,Full Pant,Half Pant","Saree","Mobile,Laptop etc..","prasur cooker,etc..","Cricker Bat,Ball etc..");
		Shopping.addtocart("T-Shirt",5,250);
		Shopping.delivery("Falapur,Nadigaon,Bhadrak,Odisha",756119,"Cash");
	}
}
