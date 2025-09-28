import java.util.Scanner;
class Demo9 
{
	//String schoolName ="Nadigaon High School";
	//String schoolLocation="Nadigaon";
	public static void main(String[] args) 
	{
		Scanner sca =new Scanner(System.in);
		
		System.out.println("Student Id");
		int sdudentId =sca.nextInt();
		
		System.out.println("Student Roll Number");
		int studentRollNum=sca.nextInt();
		
		System.out.println("Student Name");
		String studentName=sca.nextLine();
		
		System.out.println(studentName);
		//System.out.println(schoolName);
		//System.out.println(schoolLocation);
	  
	}
}
