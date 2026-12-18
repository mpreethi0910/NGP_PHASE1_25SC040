import java.util.*;
class Main{
    void add(int a,int b){
        System.out.println(a+b);
    }
    void add(int a,int b,int c)
    {
        System.out.println(a+b+c);
    }



	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	     System.out.println("Different number of parameter");
	    int a=sc.nextInt();

	    int b=sc.nextInt();
	    int c=sc.nextInt();
	    Main m=new Main();
	    m.add(a,b);
	    m.add(a,b,c);
	   
	    
	    
	}
}
import java.util.*;
class Main{
    void add(int a,float b){
        System.out.println(a+b);
    }
    void add(float c,char d)
    {
        System.out.println(c+d);
    }



	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Different type of parameter");
	    int a=sc.nextInt();
	    float b=sc.nextFloat();
	    float c=sc.nextFloat();
	    char d=sc.next().charAt(0);
	    Main m=new Main();
	    m.add(a,b);
	    m.add(c,d);
	   
	    
	    
	}
}
import java.util.*;
class Main{
    void add(int a,float b){
        System.out.println(a+b);
    }
    void add(float a,int b)
    {
        System.out.println(a+b);
    }



	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Different order of parameter");
	    int a=sc.nextInt();
	    float b=sc.nextFloat();
	    
	    Main m=new Main();
	    m.add(a,b);
	    m.add(b,a);
	   
	    
	    
	}
}
