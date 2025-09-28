import java.util.Scanner;
class NotMatchPasswordException extends Exception
{     
	public NotMatchPasswordException(String pt){
		System.out.println(pt);
	}
}
class Passward 
{
	public static void main(String[] args)throws NotMatchPasswordException
	{
		Scanner scn=new Scanner(System.in);
		
		
		while (true)
		{
		System.out.println("Inter Password");
		String a123=scn.next();
		
		if(a123.equals("123")){
			System.out.println("Sucess");
		}else{
			throw new NotMatchPasswordException("faild");
		}
		}
	}
}
