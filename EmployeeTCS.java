class EmployeeTCS 
{   
	String eName;
	int    eId;
	double eSalary;
	String eComName;
	public EmployeeTCS(String eName,int eId,double eSalary,String eComName){
	       this.eName=eName;
	       this.eId=eId;
	       this.eSalary=eSalary;
	       this.eComName=eComName;
	}
	public String toString(){
		return eName+" "+eId+" "+eSalary+" "+eComName;
	}
	public static void main(String[] args) 
	{   
		EmployeeTCS e1=new EmployeeTCS("Sukanta Nayak", 100,1500.00,"TCS");
		EmployeeTCS e2=new EmployeeTCS("Saroj Sahoo" ,102,1800.00,"TCS");
		EmployeeTCS e3=new EmployeeTCS("Sumanta Nayak",103,1500.00,"TCS");
		EmployeeTCS e4=new EmployeeTCS("Sunil Nayak",104,1400.00,"TCS");
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
		System.out.println(e4);
	}
}
