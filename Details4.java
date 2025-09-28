abstract class Details{
	  
	   abstract void student1();
	   abstract void student2();
	   abstract void student3();
	   abstract void student4();
	   abstract void student5();
	   abstract void student6();
}
abstract class Details1 extends Details
{   
	public void student1(){
		 System.out.println("Student Id");
	}
	public void student2(){
		 System.out.println("Student Name");
	}
}
abstract class Details2 extends Details1
{   
	public void student3(){
		 System.out.println("Student RollNO.");
	}
}
abstract class Details3 extends Details2
{    
	public void student4(){
		 System.out.println("Student Gander");
	}
	public void student5(){
		 System.out.println("Student Age");
	}
}
public class Details4 extends Details3
{    
	public void student6(){
		 System.out.println("Student Register Number ");
    }
	public static void main(String... args){
		 Details4 d =new Details4();
		 d.student1();
		 d.student2();
		 d.student3();
		 d.student4();
		 d.student5();
		 d.student6();
	}
}