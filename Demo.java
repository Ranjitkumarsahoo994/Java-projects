class Demo 
{   public void oprator(){
	     System.out.println("Addition +");
    }
	public void oprator(int a){
	     System.out.println("Subtraction -");
    }
	public void oprator(int a,int b){
	     System.out.println("multiplication *");
    }
	public void oprator(int a,String b,double c){
	     System.out.println("Division /");
    }
	public static void main(String[] args) 
	{    Demo d =new Demo();
		 d.oprator();
		 d.oprator(455);
		 d.oprator(120,150);
		 d.oprator(140,"Multi",1200.00);
	}
}
