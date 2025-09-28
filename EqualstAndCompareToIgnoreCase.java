class EqualstAndCompareToIgnoreCase 
{
	public static void main(String[] args) 
	{   
		String a ="Dog";
		String b ="Cat";
		String c ="Donkey";
		String d ="dog";
		
		System.out.println("-----Equals To IgnoreCase----");
		System.out.println(a.equalsIgnoreCase(d));
		System.out.println(a.equalsIgnoreCase(b));
		System.out.println(a.equalsIgnoreCase(c));
		System.out.println(b.equalsIgnoreCase(c));
		System.out.println(c.equalsIgnoreCase(a));
		System.out.println("-----Compare To IgnoreCase-----");
		System.out.println(a.compareToIgnoreCase(d));
		System.out.println(a.compareToIgnoreCase(b));
		System.out.println(a.compareToIgnoreCase(c));
		System.out.println(b.compareToIgnoreCase(c));
		System.out.println(c.compareToIgnoreCase(a));
	}
}
