/*import java.io.*;
class Files 
{
	public static void main(String[] args)throws Exception 
	{

		FileInputStream fis=new FileInputStream("kr.txt");

		//int data=fis.read();

		//while((data=fis.read())!=-1)
		//{
		//	System.out.print((char)data);
		//}

		//System.out.println((char)data);

		fis.close();


		

		
	}
}*/

/*import java.io.*;

class Demo
{
    public static void main(String args[]) throws Exception
    {
        FileInputStream fis = new FileInputStream("kr.txt");

        byte arr[] = new byte[20];

        int count = fis.read(arr);

        System.out.println("Bytes Read = " + count);

        System.out.println(new String(arr,0,count));

        fis.close();
    }
}*/

/*import java.io.*;

class Demo
{
    public static void main(String args[]) throws Exception
    {
        FileInputStream fis = new FileInputStream("kr.txt");

        byte arr[] = new byte[10];

        int count;

        while((count = fis.read(arr)) != -1)
        {
            System.out.print(new String(arr, 0, count));
        }

        fis.close();
    }
}*/

/*import java.io.*;

class Demo
{
    public static void main(String args[]) throws Exception
    {
        FileInputStream fis = new FileInputStream("kr.txt");

        System.out.println(fis.available());

        fis.close();
    }
}*/

/*import java.io.*;
import java.nio.channels.FileChannel;

class Demo
{
    public static void main(String args[]) throws Exception
    {
        FileInputStream fis = new FileInputStream("kr.txt");

        FileChannel fc = fis.getChannel();

        System.out.println(fc.size());

        fis.close();
    }
}*/


/*import java.io.*;

class Demo {
    public static void main(String args[]) throws Exception {
        DataOutputStream dos =
            new DataOutputStream(new FileOutputStream("two.txt"));

        dos.writeInt(101);
        dos.writeUTF("Jai");

        dos.close();
    }
}*/

/*import java.io.*;

class Demo {
    public static void main(String args[]) throws Exception {
        DataInputStream dis =
            new DataInputStream(new FileInputStream("data.txt"));

        int id = dis.readInt();
        String name = dis.readUTF();

        System.out.println(id);
        System.out.println(name);

        dis.close();
    }
}*/

/*import java.util.Arrays;
import java.util.stream.*;
class Demo
{
	
	{
		int[] nums={1,1,2,2,3};
		

		
			int i=0;
			for(int j=i+1; j<nums.length; j++)
			{
				if(nums[i]!=nums[j])
				{
					i++;
					nums[i]=nums[j];
					
					
				}
			}
		
		for(int k=0; k<=i; k++)
		{
			System.out.println(nums[k]);
		}*/


   
/*class Demo
{
	int id;
	String name;

	void show(int id, String name)
	{
		id=id;
		name=name;
		System.out.println(id);
		System.out.println(name);

	}
    public static void main(String args[])
    {
		Demo d=new Demo();
		d.show(50,"rahul");
        
    }
}*/
		
		



/*class User
{
    int number;
    String userName;
    String email;

    User(int number)
    {
        this(number, "not provided username", "not provided email");
    }

    User(int number, String userName)
    {
        this(number, userName, "not provided email");
    }

    User(int number, String userName, String email)
    {
        this.number = number;
        this.userName = userName;
        this.email = email;
    }

    void display()
    {
        System.out.println(number + " " + userName + " " + email);
    }

    public static void main(String args[])
    {
        User u1 = new User(554555544);
        User u2 = new User(363636363, "ravi");
        User u3 = new User(669696966, "logo", "jade@gmail.com");

        u1.display();
        u2.display();
        u3.display();
    }
}*/

/*class Demo
{
	int id=101;
	float salary=5000.0f ;

	static String company="Tcs";

	//String company;
	 public static void main(String args[])
	{
		 Demo d1=new Demo();
		 Demo d2=new Demo();
		 d2.company="cogniznt";

		 System.out.println(d1.id);
		  System.out.println(d1.salary);
		  System.out.println(d1.company);

		   System.out.println(d2.id);
		  System.out.println(d2.salary);
		  System.out.println(d2.company);

		 

	}

}*/



/*class Parent
{
	Parent(int x)
	{
		System.out.println(x);
	}
}
class Child extends Parent
{
	Child(String name, int x)
	{
		super(x);
		System.out.println(name);
	}
}
class Main
{
	 public static void main(String[] args)
	{
		

	Child c=new Child("jai",10);
	}
}*/



/*class Car
{
	class Engine
	{
		void start()
		{
			System.out.println("Engine started");
		}
	}
}
class Demo
{
	 public static void main(String[] args)
	{
		 Car c=new Car();

		 Car.Engine e=c.new Engine();
		 e.start();
	}

}*/



/*interface Camera
{
	void takePhoto();
}

interface Music
{
	void playMusic();
}

class Mobile implements Camera,Music
{
	public void takePhoto()
	{
		System.out.println("photo is clicked");
	}
	public void playMusic()
	{
		System.out.println("music is playing");

	}
}

	
class Demo
{
	public static void main(String[] args)
	{
		Mobile m=new Mobile();
		m.takePhoto();
		m.playMusic();
		

		

		
	}

}*/

/*interface Payment
{
    void pay(double amount);
}
class NetBanking implements Payment
{
    public void pay(double amount)
    {
        System.out.println("Paid using Net Banking");
    }
}
class Shopping
{
    Payment payment;

    Shopping(Payment payment)
    {
        this.payment = payment;
    }

    void checkout()
    {
        payment.pay(1000);
    }
}
Shopping s3 = new Shopping(new NetBanking());*/





/*import java.util.Scanner;
class Demo
{
	void method3(int a, int b)throws ArithmeticException
	{
		int c=a/b;
		System.out.println(c);
		

	}
	void method2(int a, int b)//throws ArithmeticException
	{
		method3(a,b);

	}
	void method1(int a, int b)//throws ArithmeticException
	{
		method2(a,b);
	}*/


/*class Demo
{
	static int balance=0;

	static void deposit(int amount)throws Exception
	{
        
		if(amount>0)
		{
			balance=amount+balance;
			System.out.println(balance);
		}
		else
		{
			throw new Exception("Invalid amount deposited");
		}

	}

	static void withdraw(int amount)throws Exception
	{
		
		if(amount<=0)
		{
			throw new Exception("Invalid amount");
		}
		else if(amount> balance)
		{
			throw new Exception("Insufficient balance");
		}
		else
		{
			 balance = balance - amount; 
            System.out.println("Withdrawn: " + amount);
            System.out.println("New Balance: " + balance);

		}
		



	}
	static void check()
	{
		System.out.println("current balance"+balance);
		


	}

	public static void main(String[] args)
	{
		Demo d=new Demo();

		try
		{
			deposit(1000);
			withdraw(5000);
			check();
			
		}
		catch (Exception e)
		{
			System.out.println(e);
		}

	}
}*/

/*class MyException extends Exception
{

      MyException(String msg)
	{
		  super(msg);
	}
}
class Demo
{
	void display(Exception e)throws Exception
	{

	   throw new MyException("Arithmetic Exception");
		
      
	  
	}


	
	public static void main(String[] args)throws Exception
	{
		Demo t=new Demo();
		
		try
		{
			
			int a=10/0;
			//System.out.println(a);
			//throw new MyException("Arithmetic exception"); 
			


		}
		catch (Exception e)
		{
			try
			{
				t.display(e);
			}
			catch (MyException me)
			{
				System.out.println(me.getMessage());
			}
			
		}

	}

}*/

  
	
/*class Thread
{

}


class Demo extends Thread
{
    public static void main(String[] args)
    {
        Thread s = Thread.currentThread();
       // Thread s = new Thread();

        System.out.println(s.getName());

        System.out.println(s.getPriority());

        s.setName("Thread-1");

        System.out.println(s.getName());
    }
}*/

/*class Demo
{
	void hello()
	{
		System.out.println("hello");
	}
	static void change()
	{
		System.out.println("Rahul");
	}
}
class Hello 
{
	void raghu()
	{
		System.out.println("mastro");
	}
	static void chinnu()
	{
		System.out.println("chinnu");
	}

	void main()
	{

		

		
		//hello();
		//change();
		raghu();
		chinnu();



	}

	
}*/


    





			
			
		





		
		
		
			
		
		
		
          
        
   
