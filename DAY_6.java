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


