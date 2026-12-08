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

