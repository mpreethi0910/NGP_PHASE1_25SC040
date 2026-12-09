//1
import java.util.*;
class main{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int hr=sc.nextInt();
        int min=sc.nextInt();
        int sec=sc.nextInt();
        if((hr>=0&&hr<=23)&&(min>=0&&min<=59)&&(sec>=0&&sec>=59)){
            System.out.println("VALID");
        }else{
            System.out.println("INVALID");
        }
        
    }
}
//2
import java.util.*;
class Main1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        switch(a){
            case 1:
                System.out.println("CSE");
                break;
            case 2:
                System.out.println("EEE");
                break;
            case 3:
                System.out.println("CSBS");
                break;
            case 4:
                System.out.println("CS");
                break;
            case 5:
                System.out.println("AIML");
                break;
            default:
            System.out.println("INVALID");
            
            
        }
        }
}
//3
import java.util.*;
class Main2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        char ch=sc.next().charAt(0);
        switch(ch){
            case '+':
                System.out.println(a+b);
                break;
            case '-':
                System.out.println(a-b);
                break;
            default:
            System.out.println("INVALID");
            
            
        }
        }
}
//4
import java.util.*;
class Main3{
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        for(int i=a;i<b;i++){
            System.out.println(i);
        }
        
    }
}
//5
import java.util.*;
class Main4{
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        int a=sc.nextInt();
        for(int i=1;i<a;i++){
            if(a%i==0){
            System.out.println(i);
        }
        }
    }
}
//6
import java.util.*;
class Main5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial = " + fact);
    }
}
//7
import java.util.*;
class Main6{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        for (int i = 1; i <= b; i++) {
           System.out.println(a+"*"+i+"="+a*i);
        }
        
    }
//8
import java.util.*;
class Main 7{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=0;
		for (int i = 1; i <= b; i++) {
		    c=c+b;
			System.out.println(a+"*"+i+"="+c);
		}

	}
}

//9
import java.util.*;
class Main8{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		while(a!=0) {
			a/=10;
			count++;
		}
		System.out.println(count);

	}

}
//10
import java.util.*;

class Main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int sum = 0;

        while(a != 0) {
            int n= a % 10;
            sum = sum +n;
            a = a / 10;
        }

        System.out.println(sum);
    }
}
//11
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int rev= 0;
    
        while(a != 0) {
            int n= a % 10;
            rev = rev*10+n;
            a = a / 10;
        }

        System.out.println(rev);
    }
}
//12
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int search=sc.nextInt();
        int b=0;
        
         while(a != 0) {
            int d= a % 10;
            if(d==search)
            b++;
            a = a / 10;
        }
        System.out.println(b);
    }
}


