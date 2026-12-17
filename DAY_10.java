//SINGLE INHERITANCE
class grandfather{
    void gen1(){
       System.out.println("SILVER");
    }
}class father extends grandfather{
    void gen2(){
        System.out.println("GOLD");
    }
}
public class Main
{
	public static void main(String[] args) {
	   father f=new father();
	   f.gen2();
	   f.gen1();
	}
}
//MULTILEVEL INHERITANE
class grandfather{
    void gen1(){
       System.out.println("SILVER");
    }
}class father extends grandfather{
    void gen2(){
        System.out.println("GOLD");
    }
}class son extends father{
    void gen3(){
        System.out.println("DIAMOND");
    } 
}
public class Main
{
	public static void main(String[] args) {
	  System.out.println("****Multilevel Inheritance****");
	  System.out.println("Son properties");
	  son s=new son();
	  s.gen3();
	  s.gen2();
	  s.gen1();
	  System.out.println("Father properties");
	  father f=new father();
	  f.gen2();
	  f.gen1();
	  System.out.println("Grandfather properties");
	  grandfather g=new grandfather();
	  g.gen1();
	  
	}
}
//hiearchical properties
class father{
    void gen1(){
       System.out.println("GOLD");
    }
}class son extends father{
    void gen11(){
        System.out.println("DIAMOND");
    }
}class daughter extends father{
    void gen12(){
        System.out.println("PLATINIUM");
    } 
}
public class Main
{
	public static void main(String[] args) {
	  System.out.println("****HIEARCHICAL Inheritance****");
	  System.out.println("daughter properties");
	  daughter d=new daughter();
	  d.gen12();
	  d.gen1();
	  System.out.println("son properties");
	  son s=new son();
	  s.gen11();
	  s.gen1();
	  System.out.println("father properties");
	  father f=new father();
	  
	  f.gen1();
	  
	}
}

