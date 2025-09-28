import java.util.Scanner;
class MoneyCountings 
{
	public static void main(String[] args) 
	{   Scanner scn=new Scanner(System.in);
		
		System.out.println("Enter 1 Rupees coin or Note");
		int one =scn.nextInt();
		int oneRupee=one*1;
		
		System.out.println("Enter 2 Rupees coin or Note");
		int two =scn.nextInt();
		int twoRupee=two*2;
		
		System.out.println("Enter 5 Rupees coin or Note");
		int five =scn.nextInt();
		int fiveRupee=five*5;
		
		System.out.println("Enter 10 Rupees Note or coin");
		int ten =scn.nextInt();
		int tenRupee=ten*10;
		
		System.out.println("Enter 20 Rupees Note or coin");
		int twenty =scn.nextInt();
		int twentyRupee=twenty*20;
		
		System.out.println("Enter 50 Rupees Note");
		int fifty =scn.nextInt();
		int fiftyRupee=fifty*50;
		
		System.out.println("Enter 100 Rupees Note");
		int oneHundred =scn.nextInt();
		int oneHundredRupee=oneHundred*100;
		
		System.out.println("Enter 200 Rupees Note");
		int twoHundred =scn.nextInt();
		int twoHundredRupee=twoHundred*200;
		
		System.out.println("Enter 500 Rupees Note");
		int fiveHundred =scn.nextInt();
		int fiveHundredRupee=fiveHundred*500;
		
		int totalAmount=oneRupee+twoRupee+fiveRupee+tenRupee+twentyRupee+fiftyRupee+oneHundredRupee+twoHundredRupee+fiveHundredRupee;
		System.out.println("Total Amount ="+totalAmount);
	}
}
