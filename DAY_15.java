//sum of the given element
import java.util.*;
class Main{
    static int sum(int a[],int n){
        if(n==0)
        return 0;
        return a[n-1]+sum(a,n-1);
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(sum(a,n));
    }
}
//max 
import java.util.*;
class Main{
    static int max(int a[],int n){
       if(n==1)
       return a[0];
       int res=max(a,n-1);
       if(a[n-1]>res)
       return a[n-1];
       return res;
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n]; 
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(max(a,n));
    }
}
