interface A
{   void m1();
    void m2();
}
interface B
{    public abstract void m3();
    public abstract void m4();
}
interface C extends A,B
{     public abstract void m5();
}
abstract class D implements C
{
    public void m1(){
		 System.out.println("Hello A m1");
    }
	public void m2(){
		 System.out.println("Hello A m2");
    }
}
class E extends D
{   public void m3(){
	     System.out.println("Hello B m3 ");
 }
   public void m4(){
	    System.out.println("Hello B m4");
 }
   public void m5(){
	    System.out.println("Hello C m5");
   }

	public static void main(String[] args) 
	{    E e=new E();
	     e.m1();
	     e.m2();
	     e.m3();
	     e.m4();
	     e.m5();
		
	}
}
