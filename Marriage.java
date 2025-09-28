import java.util.Scanner;
class CanNotMarriageException extends Exception 
{   
	public CanNotMarriageException(String call){
		System.out.println(call);
	}
}
class Marriage 
{
	public static void main(String[] args) throws CanNotMarriageException 
	{   while(true){
		Scanner sc =new Scanner(System.in);
	
		System.out.println("Enter Your Age");
		int marriageAge=sc.nextInt();
		
		if(marriageAge>=21){
			System.out.println("You Elligible To Marriage");
		}else{
			throw new CanNotMarriageException("You Not Elligible To Marriage");
		}
	  }	
	}
}
