//class Demo 
//{
	//public static void main(String[] args) 
	//{
		/*int a[]={10,70,80,46};
		for(int i=0; i<a.length; i++)
		{
			System.out.println(ia[i]);


		}*/

		//int a[]={10,70,80,46};
		//int sum=10;
		//for(int b:a)
		//{
		//	sum =sum+b;
			
		//}
		//for (int b : a) { ... }
        //This loop runs once for each element in the array.
         //Inside the loop, we are accumulating the sum by adding each element to the sum variable.
			//System.out.println(sum);


			/*int add(int a,int b)
		     {
				int c=a+b;
				return c;
			 }

				public static void main(String args[])
	             {
					//cant reuse with same object
					int x=new Demo().add(90,40);
					System.out.println(x);

					//code reused with same object reference d two times


					//Demo d=new Demo();
					//int y=d.add(43,40);
					//int s=d.add(90,45);
					//System.out.println(y);
					//System.out.println(s);


					        //(or)//
					Demo d = new Demo();
                    System.out.println(d.add(10, 20));
                    System.out.println(d.add(30, 40));  // reusing the same object

				}*/

			/*	int max(int a, int b)
		          {
					if(a>b)
						return a;
					else
						return b;
				  }

				public static void main(String args[])
					  {
					new Demo().max(17,80);
					//System.out.println(x);

					Demo d=new Demo();
					System.out.println(d.max(12,60));
					  }
}*/


	/*class Demo
	{
		int addElements(int[] a)
		{
			int sum=0;
			for(int b:a)
			{
				sum=sum+b;
			}
			return sum;
		}
		
		public static void main(String args[])
		{
		
		int[] x={10,78,89,90};


		//Demo d=new Demo();
		int y=d.addElements(x);
		System.out.println(y);
		        //(or);
	     int y =new Demo().addElements(x);
		System.out.println(y);
		}

		}*/


		/*class Demo
		{
			void add(int a, int b)
			{
			int c=a+b;
			
			System.out.println(c);
			}
		
		public static void main(String args[])
		{
			//int x=new Demo().add(10,89);
			new Demo().add(78,80);
			Demo d=new Demo();
			d.add(10,20);
			
		}
		}*/
	
/*import java.util.Arrays;
import java.util.function.*;
import java.util.stream.*;


class Demo
{
    public static void main(String[] args)
    {
        Predicate<Integer> p = n -> n > 10;
        System.out.println(p.test(5));

        List<Integer> list = new ArrayList<>(Arrays.asList(10,20,30,40));

        list.stream()
            .filter(n -> n % 2 == 0)
            .forEach(n -> System.out.println(n));
    }
}*/

//interface Mobile
//{
//	void photo();
//}
/*class Oppo implements Mobile
{
	public void photo()
	{
		System.out.println("button click");
	}
	void flash()
	{
		System.out.println(" flash light with call");

	}
}*/

/*interface Oppo
{
	void call();
}

interface Vivo
{
	void charge();
	
}
class Iphone implements Vivo,Oppo
{
	public void photo()
	{
		System.out.println(" vivo click");
	}
	public void call()
	{
		System.out.println(" Oppo is calling");
	}
	public void charge()
	{
		System.out.println(" Vivo charge");
	}
	


	public static void main(String args[])
	{
        
		Iphone o=new Iphone();
		o.photo();
		o.call();
		o.charge();
		
	}
}*/

/*abstract class Atm
{
	String bankName="SBI";

	static String country="India";
	


    Atm()
    {
        System.out.println("ATM Started");
    }

   
    void insertCard()
    {
        System.out.println("Card Inserted");
    }


    void removeCard()
    {
        System.out.println("Card Removed");
    }

	abstract void withdraw(double amount);
	abstract void check();

}

class SbiAtm extends Atm
{
	double balance=50000;
	 void withdraw(double amount)
	{
		 balance=balance-amount;
		   System.out.println("Withdrawn: " + amount);

	}
	void check()
	{
		System.out.println("currnt balance:"+balance);
	}


    public static void main(String args[])
	{
		SbiAtm a=new SbiAtm();
		System.out.println(a.bankName);

        a.insertCard();
		a.withdraw(40000);
		a.check();
		a.removeCard();


	}
}*/



/*interface Vehicle
{
	void check();

	
	static void service()
	{
		System.out.println("service is available here");
	}
	private void start()
	{
       System.out.println("check fuel");
	   System.out.println("check Engine");
	}
	default void stop()
	{
		start();
		System.out.println("check connection");
	}

}

class Car implements Vehicle
{
	public void check()
	{
		System.out.println("checking");
	}

	public static void main(String[] args)
    {
		Car c=new Car();
		c.check();
		//c.start();
		c.stop();
		
		//Vehicle.service();
		//c.service();
		
	}

}*/

/*class Student
{
	int age;
	String name;
	int salary;

	
	
	Student(int age)
	{
		
          
		this(10,"jai",9000 );

	}
	Student(int age, String name, int salary)
	{
		
		this.age=age;
		this.name=name;
		this.salary=salary;
         System.out.println(age+" "+name+ salary);
	}
	


	public static void main(String[] args)
	{
		Student s1=new Student(10);
//		Student s2=new Student();


		


	}

}*/





/*class Thread 
{
	public void start()
	{
		System.out.println();
		this.run();
		

	}
	public void run()
	{
		System.out.println("parent Thread");
		

	}
	

}

class Demo extends Thread

{
	//void start()//Inherited

    public void run()

    {

        System.out.println("Child Thread");

    }

    public static void main(String[] args)
    {
        
        Demo t = new Demo();
		t.start();

		System.out.println();

       
        
    }
}*/


 

				  




/*class Demo extends Thread
{
	public void run()
	{
		System.out.println("Thread is running");

	}

	public static void main(String[] args)throws Exception
	{
		Demo d1= new  Demo();

		d1.start();

		d1.join();

		System.out.println(d1.getState());




         }
	}*/


/*interface Runnable
{
	 void run();

}
class Thread implements Runnable
{
	Runnable target;

    Thread(Runnable target)
    {
        this.target = target;
    }

    public void run()
    {
        if(target != null)
        {
            target.run();
        }
    }
	public void start()
	{
		run();
	}
} 

class MyTask implements Runnable
{
    public void run()
    {
        System.out.println("Task is running...");
    }

	public static void main(String[] args)
	{
          MyTask task=new MyTask();
		 // Thread t=new Thread(task);
		  t.start();


	}
}*/


/*class Atm
{
    synchronized void withdraw(String name)
    {
        System.out.println(name + " entered ATM");

        try
        {
            Thread.sleep(1000);
        }
        catch(Exception e){}

        System.out.println(name + " withdrawing");
        System.out.println(name + " left ATM");
    }
}

class Customer extends Thread
{
    Atm atm;
    String name;

    Customer(Atm atm, String name)
    {
        this.atm = atm;
        this.name = name;
    }

    public void run()
    {
        atm.withdraw(name);
    }
}

class Demo
{
    public static void main(String args[])
    {
        Atm atm = new Atm();

        Customer c1 = new Customer(atm, "Ravi");
        Customer c2 = new Customer(atm, "Rock");

        c1.start();
        c2.start();
    }
}*/


/*class Atm
{
	synchronized void show()
	{
		 System.out.println("Thread is Started");	
		try
		{
		  
		  System.out.println("Thread is waiting");
		   wait();
		    
		}
		catch (Exception e)
		{
		}
		System.out.println("Thread is resumed");
	   
	}
}

class User extends Thread
{
	Atm atm;

	User(Atm atm)
	{
		this.atm=atm;
	}


void hello(Atm atm)
{
	synchronized(atm)
	{
		
		//atm.show();
		 
		atm.notify();
		

	}
}

	
	
    public static void main(String args[])
	{
		Atm atm=new Atm();
		//User s=new User(atm);
		

		

		Thread t1=new Thread()
		{
			public void run()
			{
				//s.hello(atm);
				
				 s.hello(atm);
			}
		};

		Thread t2=new Thread()
		{
			public void run()
			{
               atm.show();   
			}

		};
		

		t1.start();
		t2.start();

	}
}*/


/*class Atm
{
	synchronized void show()
	{
		 System.out.println("Thread is Started");	
		try
		{
		  
		  System.out.println("Thread is waiting");
		   wait();
		    
		}
		catch (Exception e)
		{
		}
		System.out.println("Thread is resumed");
	   
	}
}
class Employee extends Thread
{
	Atm atm;

	Employee(Atm atm)
	{
		this.atm=atm;

	}

	public void run()
	{
		try
		{
			Thread.sleep(3000);
		}
		catch (Exception e)
		{
		}
		synchronized(atm)
		{
			atm.notify();
		}

		
	}
    public static void main(String args[])
	{
		Atm atm=new Atm();

		Thread t=new Thread()
		{
			public void run()
			{
				atm.show();
			}

		};
		t.start();

		Employee e=new Employee(atm);
		e.start();
		
	}
}*/




/*class Demo extends Thread
{

  
	public void run()
	{
		
		for(int i=1; i<=5; i++)
		{
			System.out.println("Thread1"+" "+i);

			try
            {
                Thread.sleep(1000);
            }
            catch(Exception e)
            {
            }
		}

	}

}
class Demo1 extends Thread
{
    public void run()
		{
			

		for(char ch='A'; ch<='E'; ch++)
		{
			
				System.out.println("Thread-2"+" "+ch);

			try
            {
                Thread.sleep(1000);
            }
            catch(Exception e)
            {
            }

			
			
		}

	  }
	

	public static void main(String args[])
	{
		

		Demo d1=new Demo();
        Demo1 d2=new Demo1();

		d1.start();
		d2.start();

			
	}

}*/

/*class TicketBooking
{
	boolean booked=false;
	String seat;

	 synchronized void book(String name,String seat)
	{
		 try
		 {
			 if(!booked)
			 {
				 booked =true;
				 Thread.sleep(1000);
				 System.out.println(name+" "+seat+" "+"booking is confirmed");
				// System.out.println(seat+" "+"is already booked");
			 }

			 else
			 {
				  System.out.println(name+" "+seat+" "+"booking is failed");

				 System.out.println(seat+" is already booked");
				 System.out.println("Booking is failed");
			 }
		

		}
		catch (Exception e){}
		 

		 
	}
}

class User extends Thread
{
	TicketBooking tb;
	String name;

	User1(TicketBooking tb,String name)
	{
		this.tb=tb;
		this.name=name;

	}
	public void run()
  {
	//synchronized(tb)
	//{
		tb.book(this.name,"A-14");
	//}
  }
}
 
  


   public static void main(String args[])
   {
	   TicketBooking tb=new TicketBooking();
	   User u1=new User(tb,"user-1");
	   User u2=new User(tb,"user-2");

	   u1.start();
	   u2.start();
   }
 }*/
