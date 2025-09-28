class Java1 
{   int a =100;
    int b =200;
	int c=a/0;
	int d=a*b;
	public static void main(String[] args) 
	{  
		Java1 a=new Java1();
		System.out.println(a.a);
		System.out.println(a.b);
		try{System.out.println(a.c);
		}catch(ArithmeticException ae){
		System.out.println(ae);
		}
		System.out.println(a.d);
		
	}
}
