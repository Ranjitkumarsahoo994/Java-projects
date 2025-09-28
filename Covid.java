import java.util.Scanner;
class CovidException extends Exception 
{   
	public CovidException(String callTN){
		System.out.println(callTN);
	}
}
class Covid 
{
	public static void main(String[] args) throws CovidException 
	{   while(true){
		Scanner sc =new Scanner(System.in);
	
		System.out.println("Enter Your Covid Status");
		String covid=sc.next();
		if(covid.equals ("Negative")){
			System.out.println("You Elligible To Travel");
		}else{
			throw new CovidException("You Not Elligible To Travel");
		}
	  }	
	}
}