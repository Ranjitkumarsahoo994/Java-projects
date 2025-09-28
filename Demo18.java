import java.util.Scanner;
class Demo18 
{
	public static void main(String[] args) 
	{
	 while(true){Scanner sc =new Scanner(System.in);
	  String name  ="JIBAN";
	  String s     =null;
	  try{System.out.println("Enter a Number");
		 int p=sc.nextInt();
		 int result=50/p;
		 System.out.println("Result="+result);
		 System.out.println(name.charAt(0));
		 System.out.println(s.length());
	   }
	   catch(ArithmeticException ae){
		   System.out.println("Zero can not Divided");
	   }
	   catch(StringIndexOutOfBoundsException si){
		   System.out.println("Index not found");
	   }
	   catch(NullPointerException n){
		   System.out.println("Null not allow");
	   }
	 }
   }
}
