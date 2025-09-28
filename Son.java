class  Father
{   
    public void bike(){
		System.out.println("Buy a new bike");
    }
	public void year(){
		 System.out.println("Purchase Year:2020");
	}
}
class Son extends Father 
{   
	public void bike(){
		 System.out.println("Buy a new Car ");
	}
	public void year(){
		 System.out.println("Purchase Year:2023");
	}
	public static void main(String[] args) 
	{    
		 Son s =new Son();
		 s.bike();
		 s.year();
	}
}
