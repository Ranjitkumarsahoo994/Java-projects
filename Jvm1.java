class Compiler1
{   
	public void test(){
		 System.out.println("Compiler Run");
	}
}
class Jvm1 extends Compiler1
{   public void test(){
	     System.out.println("Jvm Run");
	     System.out.println(this.test);
	     System.out.println(super.test);
		 
}
	public static void main(String[] args) 
	{
	    Compiler1 c =new Jvm1();
		Jvm1 j =new Jvm1();
		j.test();
	}
}
