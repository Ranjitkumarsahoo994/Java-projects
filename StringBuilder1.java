class StringBuilder1 
{
	public static void main(String[] args) 
	{   
		StringBuilder sb=new StringBuilder("BHA");
		System.out.println(sb);
		sb.append("DRAK");
		System.out.println(sb);
		
		StringBuilder sb1=new StringBuilder("MY NAME IS RANJIT SAHOO");
		System.out.println(sb1);
		sb1.insert(18,"KUMAR ");
        System.out.println(sb1);
		
		StringBuilder sb2=new StringBuilder("PIN 756127");
		System.out.println(sb2);
		sb2.replace(8,10,"19");
		System.out.println(sb2);
		
		StringBuilder sb3=new StringBuilder("Nadigaon");
		System.out.println(sb3);
		System.out.println(sb3.length());
	}
}
