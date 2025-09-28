class ThrowsExecption 
{  
	public void m1(){
	  try{m2();
	  }catch(ArithmeticException a){
		
	  }	
	}
	public void m2()throws ArithmeticException{
		m3();
		System.out.println(10/0);
	}
	public void m3()throws ArithmeticException{
		m4();
	}
	public void m4()throws ArithmeticException{
		System.out.println(10/0);
	}
	public static void main(String[] args) 
	{   
		ThrowsExecption a=new ThrowsExecption();
		a.m1();
		System.out.println("Sucess throws ArithmeticException");
	}
}
