import java.util.HashMap;

class HashMap1 
{
	public static void main(String[] args) 
	{ 
	    HashMap<Integer,String> hm=new HashMap<Integer,String>();
	
	    hm.put(1,"Jiban");
	    hm.put(2,"Sahoo");
	    hm.put(3,"Saroj");
	    hm.put(4,"Nire");
		
	    System.out.println(hm);
	    System.out.println(hm.values());
	    System.out.println(hm.keySet());
	    System.out.println(hm.get(3));
	    System.out.println(hm.get(4));
	    System.out.println(hm.size());
	    System.out.println(hm.entrySet());
	    System.out.println(hm.remove(3));
	    System.out.println(hm.entrySet());
	    System.out.println(hm.containsKey(2));
	    System.out.println(hm.containsKey(5));
	    System.out.println(hm.containsKey(3));
	    
	}
}
