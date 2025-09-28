class Empolyee
{   private String name;
    private String jobTitale;
	private double salary;
	
	public Empolyee(String name,String jobTitale,double salary){
		this.name=name;
		this.jobTitale=jobTitale;
		this.salary=salary;
	}
	
	public void setName(String name){
		this.name=name;
	}
	public String getname(){
		return name;
	}
	
	public void setJobTitale(String jobTitale){
		this.jobTitale=jobTitale;
	}
	public String getJobTitale(){
		return jobTitale;
	}
	
	public void setSalary(double salary){
		this.salary=salary;
	}
	public double getSalary(){
		return salary;
	}
	
	public void riseSalary(double percentage){
		salary=salary+salary*percentage/100;
	}
	
	public void empDetails(){
		System.out.println("Name: "+name);
		System.out.println("Jobtitale: "+jobTitale);
		System.out.println("Salary: "+salary);
	}
}
class  MainEmpolyee 
{
	public static void main(String[] args) 
	{   
		Empolyee me1=new Empolyee("Jiban Das","VMC Oprator",20000.00);
		Empolyee me2=new Empolyee("Chandan Das","CNC Oprator",18000.00);
		me1.riseSalary(15.00);
		me2.riseSalary(25.00)
		System.out.println("Empolyee 1");
		me1.empDetails();
		System.out.println("Empolyee 2");
		me2.empDetails();
		//me2.riseSalary(15.00);
		
		//me1.riseSalary(15.00);
		//me2.riseSalary(10.00);
		//System.out.println(me1);
	}
}
