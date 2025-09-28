class DemoObject 
{
	public static void main(String[] args) 
	{    
		Object [] a =new Object[10];
		a[0]=100;
		a[1]=200;
		a[2]="Saroj";
		a[3]="Raju";
		a[4]=120.00;
		a[5]=1236547893l;
		a[6]=true;
		a[7]='@';
		a[8]=12000.00d;
		a[9]=25;
		
		for(Object o:a){
		System.out.println(o);	
		}
	}
}
