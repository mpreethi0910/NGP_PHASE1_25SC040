//1.MISSING THE NO USING THE ARRAY
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   int n=sc.nextInt();
	   int a[]=new int[n-1];
	   int sum=0;
	   for(int i=0;i<n-1;i++){
	       a[i]=sc.nextInt();
	       sum+=a[i];
	       
	   }
	   int ans=n*(n+1)/2;
	   System.out.print("Missing no:"+ (ans-sum));
	}
}
//2  single no
class Solution {
    public int singleNumber(int[] nums) {
        int a=0;
        int c=0;
        for(int i=0;i<nums.length;i++){
            c=a^nums[i];
            a=c;
        }
        return c;
    }
}
//3
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int a[][] = new int[n][m];

        // Get input
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                a[row][col] = sc.nextInt();
            }
        }

        // Print output
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                System.out.print(a[row][col] + " ");
            }
            System.out.println();
        }
    }
}
//4
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int a[][] = new int[n][n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col <n; col++) {
                a[row][col] = sc.nextInt();
            }
        }
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print(a[row][col] + " ");
            }
            System.out.println();
        }
    }
}
//5
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int a[][] = new int[n][m];

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                a[row][col] = sc.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i][i] + " ");
        }
    }
}
//6
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int a[][] = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[j][i] + " ");
            }
            System.out.println();
        }
    }
}
//7
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		int i, j ,k;
		for(i=0;i<n;i++)
		a[i]=sc.nextInt();
		
		k=sc.nextInt();
		for(j=1;j<=k;j++)
		{
		    int temp=a[0];
		
		for(i=0;i<n-1;i++)
		{
		    a[i]=a[i+1];
		} 
		a[n-1]=temp;
		}
	     
		for(int c:a)
		System.out.print(c+" ");
	}
}
//8
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		int i, j ,k;
		for(i=0;i<n;i++)
		a[i]=sc.nextInt();
		
		k=sc.nextInt();
		for(j=1;j<=k;j++)
		{
		    int temp=a[n-1];
		
		for(i=n-1;i>0;i--)
		{
		    a[i]=a[i-1];
		} 
		a[0]=temp;
		}
	     
		for(int c:a)
		System.out.print(c+" ");
	}
}
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	int b=sc.nextInt();
	int c[][]=new int[a][b];
	for(int i=0;i<a;i++){
	    for(int j=0;j<b;j++){
	        c[i][j]=sc.nextInt();
	    }
	}
	for(int i=0;i<a;i++){
	    for(int j=b-1;j>=0;j--){
	        if(c[i][j]==0)
	        System.out.print("1");
	        else
	        System.out.print("0");
	        
	    }
	    System.out.println(" ");
	}
	
	}
}




