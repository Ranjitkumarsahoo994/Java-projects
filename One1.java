interface One
{   public abstract void x1(); 	
    public void x2(); 	
}
interface Two
{   abstract void x3();
    abstract void x4();
}
interface Three extends One,Two
{   void x5();
   void x6();
 }
class One1 implements Three  
{   
	public void x1(){
		 System.out.println("Hii");
	}
	public void x2(){
		 System.out.println("My");
	}
	public void x3(){
		 System.out.println("Name");
	}
	public void x4(){
		 System.out.println("Is");
	}
	public void x5(){
		 System.out.println("Saroj");
	}
	public void x6(){
		 System.out.println("Sahoo");
	}
	public static void main(String[] args) 
	{    One1 o=new One1();
	     o.x1();
	     o.x2();
	     o.x3();
	     o.x4();
	     o.x5();
	     o.x6();
    }
 }