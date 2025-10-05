class SwapTwoNumWithoutVar 
{
	public static void main(String[] args) 
	{  
	  int a =10;
	  int b =20;
		System.out.println("Before Swap");
		System.out.println("A="+a);
		System.out.println("B="+b);
		
	   	a=a+b; //a=10+20=30
	   	b=a-b; //b=30-20=10
	   	a=a-b; //a=30-10=20 
			
		System.out.println("After Swap");
		System.out.println("A="+a);
		System.out.println("B="+b);
	}
}
