// 1 BINARY SEARCH
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int target=sc.nextInt();
		int flag=0;
		int low=0;
		int high=n-1;
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		arr[i]=sc.nextInt();
		while(low<=high){
		    int mid=(low+high)/2;
		    if(arr[mid]==target){
		        System.out.print("element is found");
		        flag=1;
		        break;
		    }
		    else if(arr[mid]<target)
		    low=mid+1;
		    else
		    high=mid-1;

		   
		}
		if(flag==0)
		System.out.print("element is not found");
		
	}
}
//  BUBBLE SORT
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		int i;
		for(i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}for(i=0;i<n;i++){
		    for(int j=0;j<n-1;j++){
		        if(arr[j]>arr[j+1]){
		            int temp=arr[j];
		            arr[j]=arr[j+1];
		            arr[j+1]=temp;
		        }
		        
		    }
		}
		for(i=0;i<n;i++)
		System.out.print(arr[i]+" ");
	}
}
// SELLECTION SORT
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}for(int i=0;i<n-1;i++){
		    int mind=i;
		for(int j=i+1;j<n;j++){
		    if(arr[j]<arr[mind])
		    mind=j;
		}
		int temp=arr[i];
		arr[i]=arr[mind];
		arr[mind]=temp;
		}
		
		for(int i=0;i<n;i++)
		System.out.print(arr[i]+" ");
	}
}
//INSERTION SORT
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}for(int i=1;i<n;i++){
		    int key=arr[i];
		    int j=i-1;
		    while(j>=0&&arr[j]>key){
		        arr[j+1]=arr[j];
		        j--;
		    }
		    arr[j+1]=key;
		}
		
		for(int i=0;i<n;i++)
		System.out.print(arr[i]+" ");
	}
}

	

		
	
