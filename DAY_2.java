1. BY USING ESCAPE SEQUENCE
public class main{
    public static void main(String[] args){
        System.out.println("NGP \"CS\" batch");
    }
}
2.SCANNER
import java.util.*;
class Main1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a%10);
    }
}
3.GET THE INPUT FROM THE FLOAT IN USER USING PRINTLN
import java.util.*;
class Main2{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        float f =sc.nextFloat();
        System.out.println(f);
    }
}
4.GET THE INPUT FROM THE USER USING PRINTF
import java.util.*;
class Main3{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        float f =sc.nextFloat();
        System.out.printf("%f",f);
    }
}
5.GET THE INPUT FROM THE USER
import java.util.*;
class Main4{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        float f =sc.nextFloat();
        System.out.printf("%.2f",f);
    }
}
6.PRINT THE ONE CHARACTER
import java.util.*;
class Main5{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        char ch=sc.next().charAt(1);
        System.out.println(ch);
    }
}
7.EQUAL OR NOT
import java.util.*;
class Main6{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        if(a==0){
            System.out.println("Equal");
         }else{
             System.out.println("Not Equal");
     }    
        
    }
}
8.GREATER NO
import java.util.*;
public class Main7{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a>b){
            System.out.printf("%d is greater",a);
        }else{
            System.out.printf("%d is smaller",b);
            
        }
        
    }
}
9.POSITIVE NEGATIVE ZERO
import java.util.*;
public class Main8{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>0){
            System.out.println("POSITIVE");
            
        }else if(a<0){
            System.out.println("NEGATIVE");
        }
        else{
            System.out.println("zero");
        }
        
    }
}
10.DIVISBLE
import java.util.*;
public class Main9{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
       
        
        if(a%3==0){
            System.out.println("DIVISIBLE BY 3");
        }else{
            int b=a%3;
            System.out.println("NOT DIVISIBLE BY 3 AND REMAINDER IS"+b);
        }
        
    }
}
11.HIHELLO
import java.util.*;
public class Main10{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
       
        
        if(a%3==0){
            System.out.print("Hi");
        }if(a%5==0){
            System.out.print("Hello");
        }
    }
}
12.LEAP YEAR OR NOT
import java.util.*;
public class Main11{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a%400==0||a%4==0&&a%100!=0){
            System.out.print("Leap year");
        }else{
            System.out.print("Not leap year");
        }
    }
}
13.ELECTRICITY BILL
import java.util.Scanner;

class Main12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int units;
        double bill;

        System.out.print("Enter the units: ");
        units = sc.nextInt();

        if (units <= 100) {
            bill = units * 10;
        }
        else if (units <= 200) {
            bill = units * 15;
        }
        else if (units <= 300) {
            bill = units * 20;
        }
        else {
            bill = units * 25;
        }

        System.out.println("Electricity Bill = Rs." + bill);
    }
}
    







