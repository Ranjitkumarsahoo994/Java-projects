class Product1
{   
	private int    pid   =100;
	private String pname ="Dell";
	private double pprice =40000.00;
	
	public void setPid(int pid){
		this.pid=pid;
	}
	public int getPid(){
		 return pid;
	} 
	public void setPname(String pname){
		this.pname=pname;
	}
	public String getPname(){
		 return pname;
	} 
	public void setPprice(double pprice){
		this.pprice=pprice;
	}
	public double getPprice(){
		 return pprice;
	} 
}
class AccessSuperclass 
{
	public static void main(String[] args) 
	{    
		Product1 p=new Product1();
		p.setPid(200);
		p.setPname("HP");
		p.setPprice(35000.00);
		System.out.println("Product Id: "+p.getPid());
		System.out.println("Product name: "+p.getPname());
		System.out.println("Product Price: "+p.getPprice());
	}
}
