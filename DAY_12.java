//1. Simple program for ArrayList
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList obj=new ArrayList();
obj.add(10);
   obj.add(20);
   obj.add(30);
   obj.add("Hiiii");
   System.out.println(obj);
   
}
}
//2. Getting input for ArrayList
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList obj=new ArrayList();
Scanner sc=new Scanner(System.in);
int i,n;
n=sc.nextInt();
for(i=0;i<n;i++)
obj.add(sc.nextInt());

   System.out.println(obj);
   
}
}
//3.Bounded type
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList<Integer> obj=new ArrayList();
Scanner sc=new Scanner(System.in);
obj.add(10);
obj.add(20);
obj.add(2.5);

   System.out.println(obj);
   
}
}
o/p
error: incompatible types: double cannot be converted to Integer
obj.add(2.5);
//4.Inserting a value at given index
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList<Integer> obj=new ArrayList();
Scanner sc=new Scanner(System.in);
int n,i;
n=sc.nextInt();
for( i=0;i<n;i++)
obj.add(sc.nextInt());
System.out.println(obj);
obj.add(1,2);
System.out.println(obj);

   
}
}
//5.Printing a value at a particular index
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList<Integer> obj=new ArrayList();
Scanner sc=new Scanner(System.in);
int n,i;
n=sc.nextInt();
for( i=0;i<n;i++)
obj.add(sc.nextInt());
System.out.println(obj);
System.out.println(obj.get(3));

   
}
}
//6.Replacing a alus at the given position
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList<Integer> obj=new ArrayList();
Scanner sc=new Scanner(System.in);
int n,i;
n=sc.nextInt();
for( i=0;i<n;i++)
obj.add(sc.nextInt());
System.out.println(obj);
obj.set(2,4);
System.out.println(obj);
System.out.println(obj.get(2));

   
}
}

//7. Removing the value using index value
import java.util.*;
public class Main
{
public static void main(String[] args) {
ArrayList<Integer> obj=new ArrayList();
Scanner sc=new Scanner(System.in);
int n,i;
n=sc.nextInt();
for( i=0;i<n;i++)
obj.add(sc.nextInt());
System.out.println(obj);
obj.remove(4);
System.out.println(obj);
System.out.println(obj.get(2));

   
}
}
