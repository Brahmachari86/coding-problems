/*class Methods 
{
	static void sum(int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			System.out.println(arr[i]);
		}
	}

	

	public static void main(String[] args) 
	{
		int a[]={10,30,40};
		Methods.sum(a);

		
		
	}
}*/
 
 //import java.util.Scanner;
//class Demo
//{
  //  public static void main(String[] args) 
//	{
      /* String s = "123";
       String b="890";
	   int x=Integer.parseInt(s);
	   int y=Integer.parseInt(b);
	   int z=x+y;
	   System.out.println(z);*/

	  /*String[] s={"10","20","30"};

	 
	  int sum=0;

	   for(int i=0; i<s.length; i++)
		{
		   sum=sum+Integer.parseInt(s[i]);


		}
		System.out.println(sum);*/

	/*	Scanner sc=new Scanner(System.in);
        String s=sc.next();
		int num=Integer.parseInt(s);
		System.out.println(num*num);*/

		
      /*  Scanner sc = new Scanner(System.in);

        int sum = 0;

        System.out.println("Enter 3 numbers:");

        for (int i = 0; i < 3; i++) {
            String s = sc.next();           // read one string
            int x = Integer.parseInt(s);    // convert to int
            sum = sum + x;
        }

        System.out.println("Sum = " + sum);
    }
}*/

     //int a = Integer.valueOf("50");
     // Integer b = Integer.parseInt("50");
    //System.out.println(a + b);

	/*try{
		int x=Integer.parseInt("10A");
		System.out.println(x);

	}
	catch(NumberFormatException e)
		{
		System.err.println(e);
		}*/

		//Integer x=Integer.valueOf("123");
		//System.out.println(x);

	/*	String s="123";
        int sum=0;
		for(int i=0; i<s.length(); i++)
		{

		   int digit=Integer.parseInt(String.valueOf(s.charAt(i)));
		   sum=sum+digit;
		}
		System.out.println(sum);


         

	}
}*/

/*@FunctionalInterface
interface Greet
{
	void hello();

}
	class Demo
	{
	
	  public static void main(String[] args)
	{
		Greet g=new Demo()
		{
		 public void hello()
		{
			 System.out.println("Hello");
		}
	};
	g.hello();
	

}
	}*/

	/*@FunctionalInterface
		interface Hello
		{
		     int show(int n);
		}
		class Demo
		{
		 public static void main(String[] args)
			{
			Hello d=n->n*n;
			 System.out.println(d.show(3));
			
			}

		}*/
    //    import java.util.Scanner;
	/*	@FunctionalInterface
		interface Hello
		{
		     String show(int n);
		}
		class Demo
		{
		 public static void main(String[] args)
			{
			// Scanner sc=new Scanner(System.in);
			 //System.out.print("Enter a number: ");

			// (or)
				 Integer s=Integer.parseInt(args[0]);


			// int s=sc.nextInt();
			Hello d=(n)->
				{
				if(n%2==0)
					{
					return "Even";
					}
					else{
						return "odd";
					}
				};
		System.out.println(d.show(s));
       

			
			}

		}*/
//s@FunctionalInterface
	/*interface Greet {
    void hello();
	
}

class Demo {
    public static void main(String[] args) {
        Greet g = () -> System.out.println("Hello");
		Greet s = () -> System.out.println("jai");
        g.hello();
		s.hello();
    }
}*/

/*interface Square
{
	int show(int n);
}
class Demo
{
	 public static void main(String[] args)
	{
		/*Square s=new Square()
		{
			public int show(int n)
			{
				return n*n;
			}
		};
		System.out.println(s.show(4));

		Square s=(n)->n*n;
		System.out.println(s.show(5));

	}

}*/
/*interface Length
{
	int length(String s);
}
class Demo
{
	 public static void main(String[] args)
	{
	
	Length l=new Length()
	{
		public int length(String s)
			{
				return s.length();
			}
            
	};
	System.out.println(l.length("Hellqq"));

}
}*/

/*import java.util.function;
//import java.util.function.Consumer;
//import java.util.function.Supplier;
class Demo
{
	 public static void main(String[] args)
	{
		 Predicate<Integer> even=n->n%2==0;
		 System.out.println(even.test(10));
		  System.out.println(even.test(1));

		 Predicate<Integer> great=n->n>5;
		 System.out.println(great.test(1));

		 Consumer<String> c=s->System.out.println("Hello"+ s);
		 c.accept("kl");

		    Supplier<Double> s = () -> Math.random();

        System.out.println(s.get());
        System.out.println(s.get());



		  

	}

}*/

/*import java.util.function.*;
import java.util.stream.*;
import java.util.*;

class Demo1
{
    public static void main(String[] args)
    {
        Predicate<Integer> p = n -> n > 10;
        System.out.println(p.test(5));

        List<Integer> list = new ArrayList<>(Arrays.asList(1,20,30,40));

        list.stream()
            .filter(n -> n % 2 == 0)
            .forEach(n -> System.out.println(n));
    }
}*/

/*import java.util.*;
import java.util.stream.*;

class Demo
{
	 public static void main(String[] args)
	{
		// Stream<Integer> s=Stream.of(10,20,30);
		 //s.forEach(n->System.out.println(n));


		 List<Integer> list=new ArrayList<>(List.of(80,90,10));

		 Stream<Integer> a1=list.stream();

		 
			 a1.filter(g->g>50)
			 .forEach(System.out::println);

	}

}*/

/*import java.util.List;
import java.util.ArrayList;

class Demo {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);

        System.out.println(list);
    }
}        

              //(or)


import java.util.ArrayList;
import java.util.List;
class Demo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(java.util.Arrays.asList(80,90,10));
        System.out.println(list);
    }
}*/

/*import java.util.*;
import java.util.stream.*;
class Demo
{
	 public static void main(String[] args)
	{
		 int[] arr={10,3,4,6};

		 Arrays.stream(arr)
			 .map(s->s*2)
			     .filter(n->n>5)
			      
			    .forEach(m->System.out.println(m));
	}

}*/


/*import java.util.*;
import java.util.stream.*;
class Demo
{
	 public static void main(String[] args)
	{
          List<Integer> list=Arrays.asList(1,2,3,4);

		  List<Integer> re=
			  list.stream()
			       .filter(n->n>0)
			        .collect(Collectors.toList());
		  System.out.println(re);

	}

}*/

/*import java.util.function.BiConsumer;
class Demo
{
	public static void msg(String s,int a)
	{
		System.out.println(s);
		System.out.println(a);
		

	}
	public static void main(String[] args)
	{
		//Consumer<String> c=s->Demo.msg(s);
		//c.accept("java");

		BiConsumer<String,Integer> c=Demo::msg;
		c.accept("java",10);

	


	}

}*/

/*import java.util.*;
class Demo
{
	public static void main(String[] args)
	{
		int[] arr={10,20,30};
		int sum=Arrays.stream(arr).reduce(0,(a,b)->a+b).getAsInt();
		System.out.println(sum);
			
	}

}*/
/*import java.util.Arrays;
import java.util.*;
class Demo
{
	
	 int[] swap(int a, int b)
	{
		int x=a;
		int y=b;
	     x=x+y;
		 y=x-y;
	     x=x-y;
		 return new int[]{x,y};
		
		 
		
		  
		
	}
	






	public static void main(String[] args)
	{
		Demo d=new Demo();
		int[] result=d.swap(10,20);
		System.out.println(Arrays.toString(result));

		//int[] arr={10,20,30};

		
        



		//System.out.println(d.swap(10,20));
		//int[] arr={10,20};

		
	}

}*/

/*class Demo
{
	int sum(int[] ar)
	{
		int sum=0;
		for(int i=0; i<arr.length; i++)
		{
			sum=sum+arr[i];
		}
		return sum;
	}
	
	
	public static void main(String[] args)
	{
		int[] ar={1,2,3,4,5};
		int num=new Demo().sum(ar);
		System.out.println(num);
		
		

	}

}*/

/*class Demo
{
	int[] getSum()
	{
		int[] arr={1,2,3,4};
		return arr;

		
		
	}
	
	public static void main(String[] args)
	{
		int[] re=new Demo().getSum();
		int sum=0;
		for(int i=0; i<re.length; i++)
		{
			sum=sum+re[i];
		}
		System.out.println(sum);

		//System.out.println(re);
		

	}

}*/

/*class Demo
{
	int reverse(int num)
	{
		int rev=0;
		for(int i=num; i>0; i=i/10)
		{
			int digit=i%10;
			rev=rev*10+digit;
			
		}
		return rev;
	}
	public static void main(String[] args)
	{
		Demo d=new Demo();
		System.out.println(d.reverse(1234));

	
		
	}


}*/

/*class Demo
{
	public static void main(String[] args)
	{
		int n=3;
		for(int i = 0; i < n; i++)
{
			System.out.println(i);
    for(int j = 0; j < n; j++)
    {
        System.out.println(j);
    }
}
		
	}

}*/


/*int sum = 0;

for(int i = 0; i < n; i++)
{
    int temp = sum + i;
}*/

/*import java.util.*;
class Demo
{

	  int[] display(int[] arr)
	{
		return arr;
		
	}

	

	public static void main(String[] args)
    {
		Demo d=new Demo();

		int[] nums={1,2,3,4};
		
		for(int i:nums)
		{
			System.out.println(i);
		}
		
		
	



	}
}*/
class Demo
{
  //  static Scanner sc = new Scanner(System.in);

   void main(String[] args)
    {
	   Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
		sc.nextLine();
		input();
		
        System.out.println(n);
		//input(sc);
	}
	static void input( )
	{
		Scanner sc=new Scanner(System.in);
		//sc.nextLine();
		String name=sc.next();
		System.out.println(name);
	}


    /*  static void input()
    {
        String name = sc.next();
        System.out.println(name);
    }*/

	

    
   
}

