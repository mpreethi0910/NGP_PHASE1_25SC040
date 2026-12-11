// 1
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    for(int row=0;row<n;row++,System.out.println()){
	    for(int col=0;col<n;col++){
	         if(row==0||row==n-1||col==0||col==n-1){
	             System.out.print("*");
	         }else{
	             System.out.print(" ");
	         }
	        }
	    }
	
	}
}

//2
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    for(int row=0;row<n;row++,System.out.println()){
	    for(int col=0;col<n;col++){
	         if(row==col||row+col==n-1){
	             System.out.print("*");
	         }else{
	             System.out.print(" ");
	         }
	        }
	    }
	
	}
}
//3
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    for(int row=0;row<n;row++,System.out.println()){
	    for(int col=0;col<n;col++){
	         if((row+col)%2==0){
	             System.out.print("0");
	         }else{
	             System.out.print("1");
	         }
	        }
	    }
	
	
/*Data Structures 
• When memory is allocated continuously, the memory blocks are 
organized in a systematic manner. 
• Data from the program is stored in the main memory (RAM). To store 
and access this data efficiently, it must be arranged in an organized way.  
• The method of organizing and managing data in memory is called a Data 
Structure. 
Definition: 
A Data Structure is a way of organizing, storing, and managing data in memory 
so that it can be accessed and modified efficiently. 
Array 
The most basic and widely used data structure is the Array. 
What is an Array? 
An array is a collection of elements of the same data type stored in 
contiguous memory locations.
Scalar Variable 
A scalar variable can store only one value. 
int n; 
float f; 
double x; 
char ch; 
Variable Stores 
n 
f 
x 
One integer 
One float 
One double 
Variable Stores 
ch 
Array 
int a[]=new int[5]; 
One character 
Stores 5 integer values using a single variable name.
Advantages of Array 
1. Stores multiple values using one variable name.  
2. Memory is allocated continuously.  
3. Easy access using index values.  
4. Reduces the number of variables.  
Syntax: 
datatype arrayname[]=new datatype[];
*/
}
}
//4
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++)
	    arr[i]=sc.nextInt();
	    for(int i=0;i<n;i++)
	    System.out.print(arr[i]+" ");
	    
	
	}

}
//5
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int sum=0;
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++){
	       arr[i]=sc.nextInt();
           sum+=arr[i];
	   
	    }
	    
	    System.out.print("the sum ="+sum);
	}
    
}
//6
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    
	    int oddcount=0 ,evencount=0;
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++){
	       arr[i]=sc.nextInt();
	       if(arr[i]%2==0){
	           evencount++;
	       }else{
	           oddcount++;
	       }
           
	   
	    }
	    
	    System.out.println("oddcount = "+oddcount);
	    System.out.println("evencount = "+evencount);
	    
	}
    
}
//7
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int temp;

        temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
//8
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        
       
        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
//9.SWAPPING WITHOUT USING ARITHMETIC OPERATOR
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        a=a^b;
        b=a^b;
        a=a^b;
        
       
        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
//10
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++)
	    arr[i]=sc.nextInt();
	    for(int j=n-1;j>=0;j--)
        System.out.println(arr[j]+" ");
	}
    
}
//11
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        int sum = 0, count = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] % 2 == 0 && arr[i] % 3 == 0) {
                sum = sum + arr[i];
                count++;
            }
        }

        if (count > 0) {
            double avg = (double) sum / count;
            System.out.printf("%.2f", avg);
        } else {
            System.out.println("No matching numbers");
        }
    }
}
//12
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++)
        arr[i] = sc.nextInt();
        int s=0;
        int e=n-1;
        while(s<e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            s++;
            e--;
            }
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
    }
//13

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int key = sc.nextInt();

        int found = 0;
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                found++;
                break;
            }
        }

        if (found != 0) {
            System.out.println("Value is found");
        } else {
            System.out.println("Value is not found");
        }
    }
}
















