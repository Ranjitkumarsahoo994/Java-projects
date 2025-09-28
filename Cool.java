class Fire
{   
	public void m1(){
		System.out.println("I am Fire");
	}
}
class  Cool extends Fire
{   
	public void m1(){
		System.out.println("I am Cool");
		super.m1();
		
	}
	/*public void display(){
		//System.out.println(this.m1);
		//System.out.println(super.m1);
		this.m1;
		super.m1;
	}*/
	public static void main(String[] args) 
	{   Cool c=new Cool();
	    //c.display();
	    c.m1();
		
	}
}
