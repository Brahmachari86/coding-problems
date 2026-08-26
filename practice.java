/*class Demo {
    int display(int a)
		{
		return a; 
		}
    double display(double a) {
		return a; 
		} // Allowed
		public static void main(String args[])
	{
			Demo d=new Demo();
			//d.display(10);
			
			System.out.println(d.display(10));
			//d.add(30.0);
	}
}*/



/*class Emp
{
int empNo;
float salary;
Emp(int empNo, float salary)
{
this.empNo=empNo;
this.salary=salary;
}
}
class Demo
{
public static void main(String args[])
{
Emp e1=new Emp(101, 5000.00f);
Emp e2=new Emp(102, 9500.00f);
System.out.println(e1.empNo+"\t"+e1.salary);
System.out.println(e2.empNo+"\t"+e2.salary);
}
}*/

/*class Demo
{
	final int x;
    Demo()
	{
		x=10;

	}
	public static void main(String args[])
	{
		Demo d=new Demo();
        System.out.println(d.x);
	}
}*/


/*class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
    void fetch() {
        System.out.println("Dog fetches the ball");
    }
}

 class Demo {
    public static void main(String[] args) {
        Dog d = new Dog();
		//d.sound();
		d.fetch();

        // ? Upcasting: Dog -> Animal
        Animal a =d;  

        a.sound(); 
		Dog d2=(Dog) a;
		d2.sound();
		d2.fetch();
		// Calls Dog's overridden method (runtime polymorphism)
        // a.fetch(); // ? Not accessible (reference type is Animal)
    }
}*/

/*abstract class A
{
	abstract void show();

	void print()
	{
		System.out.println("print method()");
	}
}
	 class B extends A
	{
		void show()
		{
			System.out.println("show method()");
		}
		void display()
		{
			System.out.println("display method()");
		}

	public static void main(String args[])
		{
		B ob=new B();
		ob.show();
		ob.display();
		ob.print();
		}
}*/

/*interface A
{
int x=10;
void show();
}
class B implements A
{
int y=20;
public void show()
{
System.out.println("show() method");
}
void display()
{
System.out.println("display() method");
}
public static void main(String args[])
{
System.out.println(A.x);
B ob=new B();
//System.out.println(B.y);
ob.show();
ob.display();
}
}*/

 /*class Demo
{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");  // modifies directly
        System.out.println(sb); // Hello World

        sb.replace(6,11, "Java");
        System.out.println(sb); // Hello Java

        sb.delete(5, 10);
        System.out.println(sb); // Hello
    }
}*/


/*class Demo
{
public static void main(String args[])
{
float x=Float.parseInt(args[0]);
int y=Integer.parseInt(args[1]);
System.out.println(x+y);
}
}*/

class Swap
{
	public static void main(String args[])
	{
		int x=10;
		int y=20;

		System.out.println("bedore swapping:x="+x + "and y="+y);
		int temp=x;
		x=y;
		y=temp;
		System.out.println("After swapping:x="+x + "and y="+y);

	//	System.out.println("bedore swapping:x="+x + "and y="+y);
	//	x=x+y;
	//	y=x-y;
	//	x=x-y;
	//
	//System.out.println("After swapping:x="+x + "and y="+y);
	}

}