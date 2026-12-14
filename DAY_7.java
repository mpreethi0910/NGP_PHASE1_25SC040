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
//8 UPPERCASE TO LOWERCASE
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        for(char ch:s.toCharArray()){
            ch=(char)(ch+32);
            System.out.print(ch);
        }
    
    }
}
//9lowercase to uppercase
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        for(char ch:s.toCharArray()){
            ch=(char)(ch-32);
            System.out.print(ch);
        }
    
    }
}
//10
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        for(char ch:s.toCharArray()){
            if(ch>='A'&&ch<='Z')
            System.out.print((char)(ch+32));
            else if(ch>='a'&&ch<='z')
            System.out.print((char)(ch-32));
            else
            System.out.print(ch);
        }
    
    }
}
//11
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String rev=" ";
        for(char ch:s.toCharArray()){
            rev=ch+rev;
           
        }
         System.out.print(rev);
    
    }
}
//12
import java.util.*;
class Main{
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int a[]=new int[256];
        for(char ch:s.toCharArray()){
           a[ch]++;
           
        }
         for(int i=0;i<256;i++){
             if(a[i]==1)
             System.out.print((char)(i));
         }
    }
}
//13
import java.util.*;
class Main{
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int a[]=new int[256];
        for(char ch:s.toCharArray()){
           a[ch]++;
           
        }
         for(int i=0;i<256;i++){
             if(a[i]==2)
             System.out.print((char)(i));
         }
    }
}
//14
import java.util.*;
class Main{
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int a[]=new int[256];
        for(char ch:s.toCharArray()){
           a[ch]++;
           
        }
         for(int i=0;i<256;i++){
             if(a[i]>1)
             System.out.print((char)(i));
         }
    }
}
//15
import java.util.*;
class Main{
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int a[]=new int[256];
        for(char ch:s.toCharArray()){
           a[ch]++;
           
        }
         for(int i=0;i<256;i++){
             if(a[i]>0)
             System.out.println((char)(i)+": "+a[i]);
           
             
             
         }
         
           
         
    }
}
//16
import java.util.*;
class Main{
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String rev="";
        for(char ch:s.toCharArray()){
           rev=ch+rev;
           
        }
        if(s.equals(rev))
        System.out.print("the string is palindrome");
        else
        System.out.print("the string is not a palindrome");
             
             
         
         
           
         
    }
}
