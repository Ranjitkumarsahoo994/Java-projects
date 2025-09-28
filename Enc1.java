class Enc1 
{  
   private int id =100;
   private String name ="Saroj";
   private double salary  =100.00;
   
   public void setId(int id){
	   this.id=id;
   }
   public int getId(){
	return id;
   }
    public void setName(String name){
	   this.name=name;
   }
   public String getName(){
	return name;
   }
   public void setSalary(double salary){
	   this.salary=salary;
   }
   public double getSalary(){
	return salary;
   }
 }
 class Cap
 { 
	public static void main(String[] args) 
	{  Enc1 e=new Enc1();
	   e.setId(500);
	   e.setName("Baru");
	   e.setSalary(4500.00);
		System.out.println(e.getId());
		System.out.println(e.getName());
		System.out.println(e.getSalary());
	}
}
