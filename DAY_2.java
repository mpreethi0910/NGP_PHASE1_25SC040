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
class Main{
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
public class Main{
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
public class Main{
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


