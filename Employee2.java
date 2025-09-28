class Employee1
{   
	String companyName    ="JJG Aero Space";  
	String companyLocation="Karnataka";
	int    empleId        =100;
	String empleName      ="Manoj Sahoo";
	String empleDepartment="VMC";
	double empleSalary    =25000.00f;
	String empleDutyshift ="Morning";
}
class Employee2 extends Employee1
{   
	String food      ="Available";
    String empleRest ="2 Hours";
	
	int    empleId   =102;
    String empleName ="Sukanta Nayak";
	String empleDutyshift="Night";	
	public static void main(String[] args) 
	{   
		Employee2 ee =new Employee2();
		System.out.println("Company Name: "+ee.companyName);
		System.out.println("Company Location: "+ee.companyLocation);
		System.out.println("Employee Id: "+ee.empleId);
		System.out.println("Employee Name: "+ee.empleName);
		System.out.println("Employee Department: "+ee.empleDepartment);
		System.out.println("Employee Salary: "+ee.empleSalary);
		System.out.println("Employee Dutyshift: "+ee.empleDutyshift);
		System.out.println("Food: "+ee.food);
		System.out.println("Employee Rest: "+ee.empleRest);
	}
}
