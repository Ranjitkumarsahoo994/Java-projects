class  ProductInfo
{   
	public void T1(){
	int     prodId     =102;
	String  prodName   ="Dell";
	double  prodPrice  =45000.00;
	char    prodSerise ='N';
}  
    public void T2(){
	int     prodId     =110;
	String  prodName   ="Lenovo";
	double  prodPrice  =40000.00;
	char    prodSerise ='L'; 
}	
    public void T3(){
	int     prodId     =115;
	String  prodName   ="HP";
	double  prodPrice  =43000.00;
	char    prodSerise ='R';
}
	public static void main(String[] args) 
	{   
		ProductInfo p = new ProductInfo();
		p.T1();
		p.T2();
		p.T3();
	}
}
