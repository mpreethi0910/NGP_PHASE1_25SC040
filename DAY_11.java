import java.util.*;
class Main{
    void add(int a,int b){
        System.out.println(a+b);
    }
    void add(int a,int b,int c)
    {
        System.out.println(a+b+c);
    }



	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	     System.out.println("Different number of parameter");
	    int a=sc.nextInt();

	    int b=sc.nextInt();
	    int c=sc.nextInt();
	    Main m=new Main();
	    m.add(a,b);
	    m.add(a,b,c);
	   
	    
	    
	}
}
import java.util.*;
class Main{
    void add(int a,float b){
        System.out.println(a+b);
    }
    void add(float c,char d)
    {
        System.out.println(c+d);
    }



	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Different type of parameter");
	    int a=sc.nextInt();
	    float b=sc.nextFloat();
	    float c=sc.nextFloat();
	    char d=sc.next().charAt(0);
	    Main m=new Main();
	    m.add(a,b);
	    m.add(c,d);
	   
	    
	    
	}
}
import java.util.*;
class Main{
    void add(int a,float b){
        System.out.println(a+b);
    }
    void add(float a,int b)
    {
        System.out.println(a+b);
    }



	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Different order of parameter");
	    int a=sc.nextInt();
	    float b=sc.nextFloat();
	    
	    Main m=new Main();
	    m.add(a,b);
	    m.add(b,a);
	   
	    
	    
	}
}
You are asked to develop a Java application using the concept of Method Overloading.

Create a class named Student with the following details:

Student Information:
- Student Name
- Register Number
- Subject Marks
Requirements
1. Create a class named Student.
2. Declare the following instance variables:
   - String studentName
   - int registerNumber
3. Create a constructor to initialize the student name and register number using user input.
4. Create three overloaded methods with the same method name calculateTotal().
Method	Description
calculateTotal(int m1, int m2)	Calculate total of 2 subjects
calculateTotal(int m1, int m2, int m3)	Calculate total of 3 subjects
calculateTotal(int m1, int m2, int m3, int m4)	Calculate total of 4 subjects
5. Get the number of subjects from the user.
6. Based on the number of subjects, call the appropriate overloaded method.
7. Display the student details and total marks.

import java.util.*;

class Student {
    String studentName;
    int registerNumber;

    Student(String n, int r) {
        this.studentName = n;
        this.registerNumber = r;
    }

    void calculateTotal(int m1, int m2) {
        System.out.println("Total Marks: " + (m1 + m2));
    }

    void calculateTotal(int m1, int m2, int m3) {
        System.out.println("Total Marks: " + (m1 + m2 + m3));
    }

    void calculateTotal(int m1, int m2, int m3, int m4) {
        System.out.println("Total Marks: " + (m1 + m2 + m3 + m4));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String n = sc.nextLine();
        System.out.println("enter your name: "+n);
        
        int r = sc.nextInt();
        System.out.println("enter roll no: "+r);
     

        Student s = new Student(n, r);

        int subjects = sc.nextInt();

        int m1, m2, m3, m4;

        switch (subjects) {

            case 2:
                m1 = sc.nextInt();
                m2 = sc.nextInt();
                s.calculateTotal(m1, m2);
                break;

            case 3:
                m1 = sc.nextInt();
                m2 = sc.nextInt();
                m3 = sc.nextInt();
                s.calculateTotal(m1, m2, m3);
                break;

            case 4:
                m1 = sc.nextInt();
                m2 = sc.nextInt();
                m3 = sc.nextInt();
                m4 = sc.nextInt();
                s.calculateTotal(m1, m2, m3, m4);
                break;

            default:
                System.out.println("Invalid number of subjects");
        }

        System.out.println("Student Name: " + s.studentName);
        System.out.println("Register Number: " + s.registerNumber);
    }
}
import java.util.*;
class payment{
    void pay(){
        System.out.println("payment shoulld be processed in bank");
    }
    
}class gpay extends payment{
    void pay(){
        System.out.println("PIN is required");
        
    }
}class credit extends payment
{
    void pay(){
        System.out.println("credit your amnt");
    }
}class Main{
    public static void main (String[] args) {
        System.out.println("++++++++++++METHODS OVERRIDING++++++++++");
        payment g=new gpay();
        g.pay();
        payment c=new credit();
        c.pay();
        
    }
}
A software development company is developing a Shape Area Calculation System for an educational application. The application should calculate the area of different geometric shapes, including Circle, Rectangle, and Triangle.

To ensure code reusability and achieve runtime polymorphism, the company decides to implement the application using Java Object-Oriented Programming concepts.

Develop a Java program by fulfilling the following requirements:

1. Create a parent class named Shape with a constructor to initialize the application and a method named calculateArea().

2. Create three child classes named Circle, Rectangle, and Triangle that inherit the Shape class.

3. Implement method overriding by overriding the calculateArea() method in all three child classes using their respective area formulas.

4. Use parameterized constructors in the child classes to initialize the dimensions of each shape.

5. Get the required dimensions (radius, length, breadth, base, and height) from the user using the Scanner class.

6. Create objects for all three child classes and pass the user-entered values through their constructors.

7. Invoke the overridden calculateArea() method using the respective objects to calculate and display the area of each shape.

	
import java.util.*;

class Shape {
    void calculatearea() {
        System.out.println("Area");
    }
}

class Circle extends Shape {
    int r;

    Circle(int r) {
        this.r = r;
    }

    void calculatearea() {
        double circle = 3.14 * r * r;
        System.out.println("Circle Area: " + circle);
    }
}

class Rectangle extends Shape {
    int l, b;

    Rectangle(int l, int b) {
        this.l = l;
        this.b = b;
    }

    void calculatearea() {
        int rectangle = l * b;
        System.out.println("Rectangle Area: " + rectangle);
    }
}

class Triangle extends Shape {
    int base, h;

    Triangle(int base, int h) {
        this.base = base;
        this.h = h;
    }

    void calculatearea() {
        double triangle = 0.5 * base * h;
        System.out.println("Triangle Area: " + triangle);
    }
}

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter radius:");
        int r = sc.nextInt();

        System.out.println("Enter length and breadth:");
        int l = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Enter base and height:");
        int base = sc.nextInt();
        int h = sc.nextInt();

        Shape s;

        s = new Circle(r);
        s.calculatearea();

        s = new Rectangle(l, b);
        s.calculatearea();

        s = new Triangle(base, h);
        s.calculatearea();
    }
}


import java.util.*;
abstract class vehicle
{
    abstract void start();
}  
class Car extends vehicle{
        void start()
        {
        System.out.println(" Car starts by using key");
        }
}
class Bike extends vehicle{
    void start()
    {
       System.out.println(" Bike starts by using selfstart");
    }
}
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        Car obj1=new Car();
        obj1.start();
        Bike obj2=new Bike();
        obj2.start();
        // vehicle obj3=new vehicle();
        // obj3.start();
    }
}


import java.util.*;
abstract class vehicle
{
    abstract void start();
}  
class Car extends vehicle{
        void start()
        {
        System.out.println(" Car starts by using key");
        }
}
class Bike extends vehicle{
    void start()
    {
       System.out.println(" Bike starts by using selfstart");
    }
}
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        Car obj1=new Car();
        obj1.start();
        Bike obj2=new Bike();
        obj2.start();
        vehicle obj3=new vehicle();
         obj3.start();
    }
}
Main.java:27: error: vehicle is abstract; cannot be instantiated
        vehicle obj3=new vehicle();
                     ^
1 error


import java.util.*;
abstract class vehicle
{
    abstract void start();
}  
class Car extends vehicle{
        void s()
        {
        System.out.println(" Car starts by using key");
        }
}
class Bike extends vehicle{
    void start()
    {
       System.out.println(" Bike starts by using selfstart");
    }
}
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        Car obj1=new Car();
        obj1.s();
        Bike obj2=new Bike();
        obj2.start();
        //vehicle obj3=new vehicle();
         //obj3.start();
    }
}
Main.java:8: error: Car is not abstract and does not override abstract method start() in vehicle
class Car extends vehicle{
^
1 error
	interface camera{
     void photo();
}
interface music{
    void playsongs();
}
class vivo implements camera,music{
     public void photo()
        {
            System.out.println("clarity is good");
        }
     public void playsongs(){
        System.out.println("sound is clear without music");
    }
    
}
class Main{
    public static void main (String[] args) {
        vivo obj =new vivo();
        obj.photo();
        obj.playsongs();
    }
    
}

An online shopping application supports different payment methods such as Google Pay and Credit Card.

The application wants to implement a common interface called Payment to process different payment methods.

Requirements:
1. Create an interface Payment.
2. Declare an abstract method pay(double amount).
3. Create two classes GooglePay and CreditCard that implement the interface.
4. Override the pay() method in both classes.
5. Get the payment amount and payment choice from the user.
6. Display the payment details.

