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
//4
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int w=0;
        for(char ch:s.toCharArray())
        {
            if(ch==' ')
            w++;
        }
       
        System.out.print("No of words:"+(w+1));
    }
}
//5
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().trim();
        int w=0;
        for(char ch:s.toCharArray())
        {
            if(ch==' ')
            w++;
        }
       
        System.out.print("No of words:"+(w+1));
    }
}
//6
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().trim();
        int w=0;
        for(char ch:s.toCharArray())
        {
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            w++;
        }
       
        System.out.print("NO OF VOWELS: "+w);
    }
}
//7
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().toUpperCase();
        int w=0;
        for(char ch:s.toCharArray())
        {
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            w++;
        }
       
        System.out.print("NO OF VOWELS: "+w);
    }
}
