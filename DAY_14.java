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
//*******
import java.util.*;
class  Main{
    static void fun(int n){
        if(n==0)
        return ;
        fun (n-1);
        fun(n-1);
        System.out.print("*");
    }
    public static void main(String[] args){
        fun(3);
    }
} 
//product of each digit
import java.util.*;
class  Main{
    static int dig(int n){
        if(n==0)
        return 1;
        int res=dig(n/10);
        return res*(n%10);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=dig(n);
        System.out.println("product of each digit:"+ans);
    }
} 
//power of two
import java.util.*;

class Main {
    static int power(int n, int m) {
        if (m == 0)
            return 1;

        return n * power(n, m - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int ans = power(n, m);

        System.out.println("Power is: " + ans);
    }
}

//power of three 
import java.util.*;

class Main {
    static boolean power(int n) {
        if (n == 1)
            return true;

        if (n <= 0 || n % 3 != 0)
            return false;

        return power(n / 3);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (power(n))
            System.out.println("Power of Three");
        else
            System.out.println("Not a Power of Three");
    }
}
//power of four
import java.util.*;

class Main {
    static boolean power(int n) {

        if (n == 1)
            return true;

        if (n <= 0 || n % 4 != 0)
            return false;

        return power(n / 4);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (power(n))
            System.out.println("Power of Four");
        else
            System.out.println("Not a Power of Four");
    }
}
//count the no of digit in the given no
import java.util.*;
class Main {
    static int count = 0;
    static void recursion(int n) {
    count++;
    if (n == 0)
      return;
    recursion(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        recursion(n);

        System.out.println("Number of recursion calls: " + count);
    }
}







