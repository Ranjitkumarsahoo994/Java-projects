import java.util.Scanner;
class Demo8 
{   static String schoolName ="Nadigaon High School";
    static String schoolLocation ="Nadigaon";
	public static void main(String[] args) 
	{  while (true){
	   int    sId;
	   String sName;
	   String sRollNum;
		
	   Scanner scn =new Scanner(System.in);
		
		 System.out.println("Student Id");
	     sId =scn.nextInt();
	     scn.nextLine();
		 
		 System.out.println("Student Name");
		 sName =scn.nextLine();
		
		 System.out.println("Student Roll Number");
		 sRollNum=scn.nextLine();
		 
		 System.out.println("School Name:"+Demo8.schoolName);
		 System.out.println("School Location:"+Demo8.schoolLocation);
		 System.out.println("Student Id:"+sId);
		 System.out.println("Student Name:"+sName);
		 System.out.println("Student Roll Number:"+sRollNum);
		 System.out.println("******************************");
	   }
	}
}
