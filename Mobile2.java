class Mobile1 
{   
	private String mobName;
	private String mobFeature;
	private double mobPrice;
	
	public Mobile1(String mobName,String mobFeature,double mobPrice){
		this.mobName=mobName;
		this.mobFeature=mobFeature;
		this.mobPrice=mobPrice;
	}
	
	public void setMobName(String mobName){
		 this.mobName=mobName;
	}
	public String getMobName(){
		return mobName;
	}
	
	public void setMobFeature(String mobFeature){
		 this.mobFeature=mobFeature;
	}
	public String getMobFeature(){
		return mobFeature;
	}
	
	public void setMobPrice(double mobPrice){
		this.mobPrice=mobPrice;
	}
	public double getMobPrice(){
		return mobPrice;
	}
	
	public void risePrice(double amount){
		mobPrice=mobPrice+amount;
	}
	public String toString(){
		return mobName+" "+mobFeature+" "+mobPrice;
	}
}	
class Mobile2
{   
	
	public static void main(String[] args) 
	{   System.out.println("Before price Hike");
		Mobile1 m=new Mobile1("Iphone","IOS18",50000.00);
		Mobile1 m1=new Mobile1("Samsung","ANDROID16",40000.00);
		System.out.println(m);
		System.out.println(m1);
		System.out.println("After price hike Iphone");
		m.risePrice(2000.00);
		System.out.println(m);
		System.out.println("After price hike Samsung");
		m1.risePrice(1000.00);
		System.out.println(m1);
	}
}
