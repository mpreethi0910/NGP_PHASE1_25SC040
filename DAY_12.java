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


//REMOVE BY VALUE AND SIZE OF AN ARRAY
import java.util.*;
class Main{
    public static void main (String[] args) {
        ArrayList obj=new ArrayList();
        Scanner sc=new Scanner(System.in);
        int i,n;
        n=sc.nextInt();
        for(i=0;i<n;i++)
        obj.add(sc.nextInt());
        System.out.println(obj);
        obj.remove(Integer.valueOf(100));//remove by value
        System.out.println(obj);
        System.out.println(obj.size());//size of an array
    }
}
import java.util.*;
class Main{
    public static void main (String[] args) {
        ArrayList obj=new ArrayList();
        Scanner sc=new Scanner(System.in);
        int i,n;
        n=sc.nextInt();
        for(i=0;i<n;i++)
        obj.add(sc.nextInt());
        System.out.println(obj);
        obj.remove(Integer.valueOf(100));//remove by value
        System.out.println(obj);
        System.out.println(obj.size());//size of an array
         System.out.println(obj.contains(10));
         obj.clear();
          System.out.println(obj);
           System.out.println(obj.isEmpty());
    }
}
//to  find the index of the specific element the array
import java.util.*;
class Main{
    public static void main (String[] args) {
        ArrayList obj=new ArrayList();
        Scanner sc=new Scanner(System.in);
        int i,n;
        n=sc.nextInt();
        for(i=0;i<n;i++)
        obj.add(sc.nextInt());
        System.out.println(obj);
        System.out.println(obj.indexOf(10));
        System.out.println(obj.lastIndexOf(10));
           
    }
}

////linked list
1. add()
Used to add elements to the LinkedList.
obj.add(10);
obj.add(20);
Output
 
[10, 20]
2. addFirst()
Adds element at the beginning.
obj.addFirst(5);
Output
[5, 10, 20]
3. addLast()
Adds element at the end.
obj.addLast(30);
Output
[5, 10, 20, 30]
4. get()
Access a specific index element.
obj.get(1);
Output
10
5. getFirst()
Returns the first element.
obj.getFirst();
Output
5
6. getLast()
Returns the last element.
obj.getLast();
Output
30
7. set()
Used to update/replace an element.
obj.set(1, 100);
Output
[5, 100, 20, 30]
8. remove()
Removes element using index.
obj.remove(2);
Output
[5, 100, 30]
9. removeFirst()
Removes the first element.
obj.removeFirst();
Output
[100, 30]
10. removeLast()
Removes the last element.
obj.removeLast();
Output
[100]
11. contains()
Checks whether element exists or not.
obj.contains(100);
Output
true
12. size()
Returns total number of elements.
obj.size();
Output
1
13. clear()
Removes all elements from the LinkedList.
obj.clear();
14. isEmpty()
Checks whether list is empty.
obj.isEmpty();
// add the element in yhe given array
import java.util.*;
class Main{
    public static void main(String[] args){
        LinkedList obj=new LinkedList();
        Scanner sc=new Scanner(System.in);
        int n,i;
        n=sc.nextInt();
        for(i=0;i<n;i++)
        obj.add(sc.nextInt());
        System.out.println(obj);
        obj.add(200);
        obj.add(300);
        System.out.println(obj);
        obj.addFirst(5);
        System.out.println(obj);
        obj.addLast(400);
        System.out.println(obj);
       
    }
}
//linkedlist program
import java.util.*;
class Main{
    public static void main(String[] args){
        LinkedList obj=new LinkedList();
        Scanner sc=new Scanner(System.in);
        int n,i;
        n=sc.nextInt();
        for(i=0;i<n;i++)
        obj.add(sc.nextInt());
        System.out.println(obj);
        obj.add(200);
        obj.add(300);
        System.out.println(obj);
        obj.addFirst(5);
        System.out.println(obj);
        obj.addLast(400);
        System.out.println(obj);
        obj.get(4);
        System.out.println(obj.get(4));
        obj.getFirst();
        System.out.println(obj.getFirst());
        obj.getLast();
        System.out.println(obj.getLast());
        obj.set(1, 10000);
        System.out.println(obj);
        obj.remove(2);
        System.out.println(obj);
        obj.removeFirst();
        System.out.println(obj);
        obj.removeLast();
        System.out.println(obj);
        obj.contains(200);
        System.out.println(obj.contains(200));
        System.out.println(obj.size());
        obj.clear();
        System.out.println(obj);
        obj.isEmpty();
        System.out.println(obj);
    }
}
import java.util.*;
class Shopping
{
    public static void main (String[] args) {
        Scanner obj=new Scanner(System.in);
ArrayList<Integer> p=new ArrayList();
int t=0;

int n=obj.nextInt();
System.out.println("Enter product price");
for(int i=0;i<n;i++)
p.add(obj.nextInt());
System.out.println("Product Prices :");
for(int pc:p)
{
    System.out.println(pc+" ");
    t+=pc;
}
System.out.println();
double d=0;
if(t>=5000)
d=20;
else if(t>=3000)
d=15;
else if(t>=1000)
d=10;
else
d=0;
double da=d/100*t;
double fa=t-da;
System.out.println("Total Amount: Rs. "+t);
System.out.println("Discount: "+d);
System.out.println("Discount Amount: Rs. "+da);
System.out.println("Final Bill Amount: Rs. "+fa);

    }
}
import java.util.*;

public class Main
{
    public static void main(String[] args) {

        Vector<Integer> obj = new Vector<>();
        Scanner sc = new Scanner(System.in);

        int n, i;
        n = sc.nextInt();

        // 1. Add data to the Vector
        for(i = 0; i < n; i++)
            obj.add(sc.nextInt());

        System.out.println(obj);

        // 2. Add element to the first
        obj.addFirst(20);
        System.out.println(obj);

        // 3. Add element to the last
        obj.addLast(10);
        System.out.println(obj);

        // 4. Print element at particular index
        System.out.println(obj.get(2));

        // 5. Print first element
        System.out.println(obj.getFirst());

        // 6. Print last element
        System.out.println(obj.getLast());

        // 7. Change value at given index
        System.out.println(obj.set(1, 20));

        // 8. Remove element at particular index
        System.out.println(obj.remove(2));

        // 9. Remove first element
        System.out.println(obj.removeFirst());

        // 10. Remove last element
        System.out.println(obj.removeLast());

        // 11. Check whether element is present
        System.out.println(obj.contains(5));

        // 12. Return total number of elements
        System.out.println(obj.size());

        // 13. Remove all elements
        obj.clear();

        // 14. Check whether Vector is empty
        System.out.println(obj.isEmpty());

        // 15. Find first occurrence of element
        System.out.println(obj.indexOf(10));

        // 16. Find last occurrence of element
        System.out.println(obj.lastIndexOf(10));
    }
}

// 13. Stack Program
import java.util.*;

public class Main
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> s = new Stack<>();

        int n = sc.nextInt();

        // 1. Push elements into Stack
        for(int i = 0; i < n; i++) {
            s.push(sc.nextInt());
        }
        System.out.println("1. Push elements: " + s);

        // 2. Pop elements from Stack
        System.out.println("2. Pop element: " + s.pop());
        System.out.println("After Pop: " + s);

        // 3. Push elements
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("3. After Push: " + s);

        // 4. Peek - Get top element
        System.out.println("4. Peek: " + s.peek());

        // 5. Check whether Stack is empty
        System.out.println("5. Empty: " + s.empty());

        // 6. Search an element
        System.out.println("6. Search 20: " + s.search(20));

        // 7. Add element
        System.out.println("7. Add 10: " + s.add(10));
        System.out.println("After Add: " + s);

        // 8. Get element at particular index
        System.out.println("8. Get index 1: " + s.get(1));

        // 9. Set element at particular index
        System.out.println("9. Set index 1 to 100: " + s.set(1, 100));
        System.out.println("After Set: " + s);

        // 10. Check whether element is present
        System.out.println("10. Contains 30: " + s.contains(30));

        // 11. Size of Stack
        System.out.println("11. Size: " + s.size());

        // 12. Remove all elements
        s.clear();
        System.out.println("12. After Clear: " + s);

        // 13. Check empty
        System.out.println("13. Is Empty: " + s.empty());
    }
}

