//13
import java.util.*;
class Main {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int i,j;
for( i=0;i<n;i++,System.out.println())
{
   for( j=0;j<n-i;j++)
   System.out.print("*");
   for (j=0;j<i;j++ )
   System.out.print(" ");
   for (j=0;j<i;j++ )
   System.out.print(" ");
   for(j=0;j<n-i;j++)
   System.out.print("*");
}
for( i=0;i<n;i++,System.out.println())
{
   for( j=0;j<=i;j++)
   System.out.print("*");
   for (j=0;j<n-i-1;j++ )
   System.out.print(" ");
   for (j=0;j<n-i-1;j++ )
   System.out.print(" ");
   for(j=0;j<=i;j++)
   System.out.print("*");
}


}



}
//14
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<n;col++)
          System.out.print(row+1);
          
      }
}
}
//15
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          System.out.print(row+1);
          
      }
}
}
//16
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<n-row;col++)
          System.out.print(col+1);
          
      }
}
}
//17
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          System.out.print(col+1+" ");
          
      }
}
}
//18
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      int num=1;

      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          System.out.print(num++ +" ");
          
      }
    }
}//19
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      int num=1;

      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<n;col++)
          System.out.print(num++ +" ");
          
      }
    }
}
//20
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          System.out.print(row+1);
          
      }
      for(row=0;row<n-1;row++,System.out.println()){
          for(col=0;col<n-row-1;col++)
          System.out.print(n-row-1);
          
      }
      System.out.println();
    }
}
//21
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          {
              System.out.print((row%2==0 ? 1 : 2) + col*2 + " ");
          }
      }
    }
}




































