class Calculator
{   
	public static void add(){
	 int a =20;
	 int b =25;
	 int c =a+b;
		 System.out.println("a= "+a);
		 System.out.println("b= "+b);
		 System.out.println("a+b = "+c);
	}
	public static void sub(){
	 int a =20;
	 int b =25;
	 int c =a-b;
		 System.out.println("a= "+a);
		 System.out.println("b= "+b);
		 System.out.println("a-b = "+c);	
	}
	
	public static void div(){
	 int a =20;
	 int b =25;
	 int c =a/b;
		 System.out.println("a= "+a);
		 System.out.println("b= "+b);
		 System.out.println("a/b = "+c);
	}
	
	public static void mul(){
	 int a =20;
	 int b =25;
	 int c =a*b;
		 System.out.println("a= "+a);
		 System.out.println("b= "+b);
		 System.out.println("a*b = "+c);
	}	 
	
	public static void per(){
	 int      a      =436;
	 int      total  =600;
	 double   c      =100.00d*a/total;
	 
		 System.out.println("a= "+a);
		 System.out.println("total= "+total);
		 System.out.println("per% = "+c);
	}	 
	public static void main(String[] args) 
	{
	   Calculator.add();	
	   Calculator.sub();	
	   Calculator.div();	
	   Calculator.mul();
	   Calculator.per();
	}
}
