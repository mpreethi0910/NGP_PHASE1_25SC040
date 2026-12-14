//1 GET THE INPUTFROM THE USER
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(s);
    }
}
//2 
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        System.out.print(s);
    }
}
//3 WITHOUT USING INBUILD TO FIND THE LENGTH OF THE STRING
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int c=0;
        for(char ch:s.toCharArray())
        c++;
        System.out.print(c);
    }
}
