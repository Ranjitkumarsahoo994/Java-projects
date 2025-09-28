interface Bike
{   default void b1(){
	     System.out.println("Honda");
    }
    public static void b2(){
		 System.out.println("KTM");
    }
	public void b3();
}
interface Car
{   default void c1(){
	     System.out.println("Hyundai");
    }
	public static void c2(){
		 System.out.println("Suzuki");
	}
}
interface Bus extends Bike,Car
{   void m1();
}
class Plane implements Bus 
{   public void m1(){
	     System.out.println("Volvo");
    }
	public void b3(){
		 System.out.println("Hero");
	}
	public static void main(String[] args) 
	{   Plane p=new Plane();
	    p.b1();
		Bike.b2();
		p.b3();
		p.c1();
		Car.c2();
		p.m1();
	}
}
