import java.util.LinkedList;
class Linkedlist 
{
	public static void main(String[] args) 
	{   LinkedList l=new LinkedList();
	    
		l.add(100);
		l.add(200);
		l.add(254.00);
		l.add(248.00);
		l.add("Shiva");
		l.add("Kaliya");
		l.add(true);
		l.add('@');
		System.out.println(l);
		l.addFirst(123);
		System.out.println(l);
		l.addLast("Last");
		System.out.println(l);
		l.remove(5);
		System.out.println(l);
		System.out.println(l.size());
		//l.clear();
		//System.out.println(l);
		l.add(4,"Situ");
		System.out.println(l);
		l.add(100);
		System.out.println(l);
		System.out.println(l.lastIndexOf(100));
		System.out.println(l.indexOf(100));
		
		
	}
}
