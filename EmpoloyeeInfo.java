class EmpoloyeeInfo 
{   static String  companyName     ="JJG aero Space";
    static String  gstinNumber     ="29AARCA3557G1Z9";
	static String  companyLocation ="KARNATAKA";
	
    int     empoloyeeId;
	String  empoloyeeName;
	String  empoloyeeDepartment;
	double  empoloyeeSalary;
	
	public EmpoloyeeInfo(int empoloyeeId,String empoloyeeName,String empoloyeeDepartment,double empoloyeeSalary){
		 this.empoloyeeId=empoloyeeId;
		 this.empoloyeeName=empoloyeeName;
		 this.empoloyeeDepartment=empoloyeeDepartment;
		 this.empoloyeeSalary=empoloyeeSalary;
	}	 
		 
	public static void main(String[] args) 
	{    EmpoloyeeInfo e1 =new EmpoloyeeInfo(100,"Manas Das","CNC",20000.00);
	     EmpoloyeeInfo e2 =new EmpoloyeeInfo(101,"Sachin Nayak","VMC",24000.00);
	     EmpoloyeeInfo e3 =new EmpoloyeeInfo(102,"Santun Nayak","DEBOUR",17000.00);
		 
		 System.out.println("----------EmpoloyeeInfo-------------");
		 System.out.println("Empoloyee 1");
		 System.out.println("Empoloyee Id:"+e1.empoloyeeId);
		 System.out.println("Empoloyee Name:"+e1.empoloyeeName);
		 System.out.println("Empoloyee Department:"+e1.empoloyeeDepartment);
		 System.out.println("Empoloyee Salary:"+e1.empoloyeeSalary);
		 System.out.println("Company Name:"+EmpoloyeeInfo.companyName);
		 System.out.println("Company GSTIN NUMBER:"+EmpoloyeeInfo.gstinNumber);
		 System.out.println("Company Location:"+EmpoloyeeInfo.companyLocation);
		 System.out.println("-------------------");
		 System.out.println("Empoloyee 2");
		 System.out.println("Empoloyee Id:"+e2.empoloyeeId);
		 System.out.println("Empoloyee Name:"+e2.empoloyeeName);
		 System.out.println("Empoloyee Department:"+e2.empoloyeeDepartment);
		 System.out.println("Empoloyee Salary:"+e2.empoloyeeSalary);
		 System.out.println("Company Name:"+EmpoloyeeInfo.companyName);
		 System.out.println("Company GSTIN NUMBER:"+EmpoloyeeInfo.gstinNumber);
		 System.out.println("Company Location:"+EmpoloyeeInfo.companyLocation);
		 System.out.println("-------------------");
		 System.out.println("Empoloyee 3");
		 System.out.println("Empoloyee Id:"+e3.empoloyeeId);
		 System.out.println("Empoloyee Name:"+e3.empoloyeeName);
		 System.out.println("Empoloyee Department:"+e3.empoloyeeDepartment);
		 System.out.println("Empoloyee Salary:"+e3.empoloyeeSalary);
		 System.out.println("Company Name:"+EmpoloyeeInfo.companyName);
		 System.out.println("Company GSTIN NUMBER:"+EmpoloyeeInfo.gstinNumber);
		 System.out.println("Company Location:"+EmpoloyeeInfo.companyLocation);
	}
}
