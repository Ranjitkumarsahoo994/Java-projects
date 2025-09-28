import java.util.Scanner;
class StudentInfo2 
{
	static String schoolName ="Nadigaon High School";
	static String schoolLocation="Nadigaon";
	public static void main(String[] args) 
	{
		Scanner sca =new Scanner(System.in);
		
		System.out.println("Student Id");
		int sdudentId =sca.nextInt();
		
		System.out.println("Student Roll Number");
		int studentRollNum=sca.nextInt();
		
		System.out.println("Student Name");
		String studentname=sca.nextLine();
		
		System.out.println(studentname);
		System.out.println(schoolName);
		System.out.println(schoolLocation);
	  
	}
}
