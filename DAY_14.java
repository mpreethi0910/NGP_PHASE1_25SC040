//head recursion
class Main{
    static void display(int n){
        if(n>0){
        display(n-1);
        System.out.print(n+" ");
       
        }
        
    }
public static void main(String[] args) {
		int n=3;
		display(n);
	}
}
//tail recursion
class Main{
    static void display(int n){
        if(n>0){
       
        System.out.print(n+" ");
        display(n-1);
        }
        
    }
public static void main(String[] args) {
		int n=3;
		display(n);
	}
}
// sum of natural no using the recursion
import java.util.*;
class Main{
    static int sum(int n){
        if(n==0)
        return 0;
        int res=sum(n-1);
        return n+res;
    }
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		 int ans=sum(n);
		 System.out.println("sum of natural no: " +ans);
	}
}
//fact program using recursive
import java.util.*;
class Main{
    static int fact(int n){
        if(n==0||n==1)
        return 1;
        return n*fact(n-1);
    }
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		 int ans=fact(n);
		 System.out.println("fact of natural no: " +ans);
	}
}
//fib
import java.util.*;
class Main{
    static int fib(int n){
        if(n==0||n==1)
        return n;
        return fib(n-1)+fib(n-2);
    }
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		 int ans=fib(n);
		 System.out.println("fib: " +ans);
	}
}
//fib
import java.util.*;
class Main{
    static int fib(int n){
        if(n==0||n==1)
        return n;
        return fib(n-1)+fib(n-2);
    }
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		 for(int i=0;i<=n;i++){
		     System.out.print(fib(i)+" ");
		 }
	}
}







