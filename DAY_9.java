//constructor
import java.util.*;
public class Main

{
    Main(){
        System.out.println("constructor is working");
    }
	public static void main(String[] args) {
	    Main obj=new Main();
		System.out.println("Hello World");
	}
}
//default constructor
import java.util.*;
public class Main

{
    int rollno;
    String name;
    Main(){
        System.out.println(rollno+" "+name);
    }
	public static void main(String[] args) {
	    Main obj=new Main();
	}
}
//parameterized constructor
import java.util.*;
public class Main

{
    int rollno;
    String name;
    Main(int r,String n){
       this.rollno=r;
       this.name=n;
       System.out.print(rollno+" "+name);
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int r=sc.nextInt();
	    String n=sc.next();
	    Main obj=new Main(r,n);
	}
}
//copy constructor
import java.util.*;
public class Main

{
    int rollno;
    String name;
    Main(int r,String n){
       this.rollno=r;
       this.name=n;
       
    }Main(Main obj){
        obj.rollno=233445;
        obj.name="preethi";
    }void display(){
        System.out.print(rollno+" "+name);
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int r=sc.nextInt();
	    String n=sc.next();
	    Main obj=new Main(r,n);
	    Main obj1=new Main(obj);
	    obj.display();
	}
}
//area of rectangle
import java.util.*;
class Main{
    int length;
    int breadth;
    Main(int l,int b){
        this.length=l;
        this.breadth=b;
        System.out.print("area of rectangle="+(l*b));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int b=sc.nextInt();
        Main obj=new Main(l,b);
    }
}
// area of rectangle using display
import java.util.*;
class Main{
    int length;
    int breadth;
    Main(int l,int b){
        this.length=l;
        this.breadth=b;
        
    }void display(){
        System.out.print("area of rectangle="+(length*breadth));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int b=sc.nextInt();
        Main obj=new Main(l,b);
        obj.display();
    }
}
//SIMPLE INTERESTED
import java.util.*;
class Main{
    int principle;
    int rate;
    int time;
    Main(int p,int r,int t){
        this.principle=p;
        this.rate=r;
        this.time=t;
        
    }void display(){
        System.out.print("Simple Interested="+((principle*rate*time)/100));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int p=sc.nextInt();
        int r=sc.nextInt();
        int t=sc.nextInt();
        Main obj=new Main(p,r,t);
        obj.display();
    }
}

