class  Employee1
{   
	int    emplId   =120;
	String emplName ="Saroj Prusty";
	String companyName="TCS";
	double emplSalary =20000.00;

}
class Employee3 extends Employee1
{  
	int    emplId   =122;
	String emplName ="Manoj Sahoo";
	String companyName="ITC";
	double emplSalary =10000.00;
	
	public void details(){
	     System.out.println("------Employee3------");	
	     System.out.println("Employee Id: "+this.emplId);	
	     System.out.println("Employee Name: "+this.emplName);	
	     System.out.println("Company Name: "+this.companyName);	
	     System.out.println("Employee Salary: "+this.emplSalary);	
	     System.out.println("-----Employee1-----");	
	     System.out.println("Employee Id: "+super.emplId);	
	     System.out.println("Employee Name: "+super.emplName);	
	     System.out.println("Company Name: "+super.companyName);	
	     System.out.println("Employee Salary: "+super.emplSalary);	
	}
	public static void main(String[] args) 
	{   
		Employee3 e = new Employee3();
		e.details();
	}
}
