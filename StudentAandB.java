class StudentAandB
{   
	public void D1(){
		
	short    arollNum  =501;
	String   aName     ="JIBAN";
	char     aGander   ='M';
	
	     System.out.println("Student-A-D1");
		 System.out.println("Roll NO-"+arollNum);
		 System.out.println("Name-"+aName);
		 System.out.println("Gander-"+aGander);
}
    public void D2(){
		
	short   brollNum  =480;
	String  bName     ="Rajesh";
	char    bGander   ='M';
	
	     System.out.println("Student-B-D2");
		 System.out.println("Roll NO-"+brollNum);
		 System.out.println("Name-"+bName);
		 System.out.println("Gander-"+bGander);
}
	public static void main(String[] args) 
	{
		StudentAandB s =new StudentAandB();
		System.out.println("----------Student A-----  ");
		s.D1();
		System.out.println("----------Student B-----  ");
		s.D2();
	}
}
