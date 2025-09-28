class OLoading
{   public void m1(){
	     System.out.println("Hello");
 }
   public void m1(int i){
	     System.out.println("Hii");
 }
   public void m1(int i,String b){
	     System.out.println("Bayy");
 }
   public void m1(int i,String c,double j){
	     System.out.println("Tata");
 }
	public static void main(String[] args) 
	{   
		OLoading o=new OLoading();
		o.m1();
		o.m1(2);
		o.m1(12,"sahoo");
		o.m1(12,"gudu",12.00);
		
	}
}
