class MyThread extends Thread 
{   
	public void run(){
		for(int t=0;t<=20;t++){
		    System.out.println(t);
		try{
			Thread.sleep(300);
		}
		catch(InterruptedException e){	
		
		}
	  }
	}
}
class MainThread2 
{
	public static void main(String[] args) 
	{
	     MyThread t=new MyThread();
		 t.start();
	}
}
