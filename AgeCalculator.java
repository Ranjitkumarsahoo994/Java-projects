import java.util.Scanner;
class AgeCalculator 
{
	public static void main(String[] args) 
	{   
		Scanner scn=new Scanner(System.in);
		
		System.out.println("Enter Current Year");
		int currentYear =scn.nextInt();
		
		System.out.println("Enter Your Birth Year");
		int birthYear =scn.nextInt();
		
		int age =currentYear-birthYear;
		System.out.println("Your Age "+age+"years old");
	}
}
