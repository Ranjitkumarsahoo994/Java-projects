class JvmKill 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		System.out.println("Hello World!");
		System.out.println("Hello World!");
		System.out.println("Hello World!");
		try{
		System.exit(0);	
		System.out.println(10/0);
		}
		catch(ArithmeticException a){
		System.out.println("catch-1");	
		}
		finally{
			System.out.println("finally-ranjit");
		}
		System.out.println("Hello World!");
		System.out.println("Hello World!");
		System.out.println("Hello World!");
	}
}
