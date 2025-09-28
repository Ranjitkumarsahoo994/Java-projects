import java.util.Scanner;
class Calculate 
{
	public static void main(String[] args) {
		
		Scanner  scn=new Scanner(System.in);
		
		System.out.println("Enter First Number");
		int fristNum=scn.nextInt();
		
		System.out.println("Enter Second Number");
		int secndNum=scn.nextInt();
		
		System.out.println("Enter Third Number");
		int thirdNum=scn.nextInt();
		
		System.out.println("Enter Fourth Number");
		int fourthNum=scn.nextInt();
		
		int total =fristNum+secndNum+thirdNum+fourthNum;
		System.out.println("Add Four Numbers ="+total);
	}
}
