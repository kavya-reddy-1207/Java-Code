//rational operators
//  public class Demo
// {
//     public static void main(String args[])
//     {
//       int x = 10;
//       int y = 20;
//     //   boolean result = x > y;
//     // boolean result = x <= y;
//       System.out.println(result);
//     }
// }


//logical operators
// public class Demo
// {
//     public static void main(String args[])
//     {
//         int x = 8;
//         int y = 7;
//         int a = 10;
//         int b = 9;
//         // boolean result = x > y && a < b;
//         // boolean result = x > y || a < b;
//         boolean result = x < y;
//         System.out.println(!result);
//     }
// }



//conditional statements
// public class Demo
// {
//     public static void main(String args[])
//     {
//         int x = 5;
//         int y = 7;
//         if(x > y){
//             System.out.println(x);
//         } else{
//             System.out.println(y);
//             System.out.println("hello world!");
//         }

//     }
// }

// //for if statement
// public class Demo
// {
//     public static void main(String args[])
//     {
//        int x =28;
//        if(x > 10 && x <= 20)
//             System.out.println("bye");

        
//             System.out.println("hello world!");
    
//     }
// }


// //else if 
// public class Demo{
//     public static void main(String args[]){
//         int x =8;
//         int y =9;
//         int z =10;
//     if(x > y && x > z){
//         System.out.println(x);
//     } else if(y > x && y > z){
//         System.out.println(y);
//     } else {
//         System.out.println(z);
//     }
//     }
// }


//finding add or even
// public class Demo{
//     public static void main(String args[]) {
//         int n = 4;
//         int result = 0;
//         if(n%2==0){
//             result = 10;
//         } else {
//             result = 20;
//         }
//         System.out.println(result);
//     }
// }


// //ternary operator
// public class Demo{
//     public static void main(String args[]) {
//         int n = 4;
//         int result = 0;
        
//         result = n%2==0 ? 10:20;
//         System.out.println(result);
//     }
// }


// //Switch statement
// public class Demo {
//     public static void main(String args[]) {
//         char day = 1;
//         switch(day){
//             case 1:
//                 System.out.println("monday");
//                 break;
//             case 2:
//                 System.out.println("tuesday");
//                 break;
//              case 3:
//                 System.out.println("wednesday");
//                 break;
//             case 4:
//                 System.out.println("thrusday");
//                 break;
//              case 5:
//                 System.out.println("friday");
//                 break;
//             case 6:
//                 System.out.println("saturday");
//                 break; 
//             case 7:
//                 System.out.println("sunday");
//             default:
//                 System.out.println("default day");
//         }
//     }
// }


//while loop
// public class Demo {
//     public static void main(String args[]) {
//         int i = 1;
//         while( i<=4) {
//             System.out.println("hii" +  i);
//             i++;
//         }
//         System.out.println("bye" + i);
//     }
// }

// //nexted while loop
// public class Demo {
//     public static void main(String args[]) {
//         int i = 1;
//         while( i<=4) {
//             System.out.println("hii" +  i);
//             int j = 1; 
//             while( j<=3) {
//                 System.out.println("hello" + j);
//                 j++;
//             }
//             i++;
//         }
//         System.out.println("bye" + i);
//     }
// }  


//for loop
// public class Demo
// {
//     public static void main(String args[]) 
//     {
//         for(int i=0; i<=5; i++){
//             System.out.println("HI" + i);
//         }
//     }
// }

// public class Demo
// {
//     public static void main(String args[]) 
//     {
//         int n =2;
//         for(int i=n; i<=n * 10; i = i+n){
//             System.out.println(i);
//         }
//     }
// }

// public class Demo
// {
//     public static void main(String args[]) 
//     {
//         for(int i=5; i<=5 * 10; i = i+5){
//             System.out.println(i);
//         }
//     }
// }

//nested for loop
// public class Demo
// {
//     public static void main(String args[])
//     {
//         for(int i=1; i<=3; i++){
//             System.out.println("DAy" + i);
//             for(int j=1; j<=9; j++){
//                 System.out.println(" " + (j+8) + "-" + (j+9));
//             }
//         }
//     }
// }


// //object methods

// class Calculator 
// {
//  public int add(int n1, int n2){
//  return n1 + n2;
//  }
 
//  public int add(int n1, int n2, int n3){
//     return n1 + n2 + n3;
//  }
//  public double add(double n1, int n2){
//     return n1 + n2;
//  }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {  
//         Calculator obj = new Calculator();
//         int r1 = obj.add(2, 4);
//         System.out.println(r1);
//     }
// }


// class Computer 
// {
//     public void getMusic(){
//         System.out.println("play Music..");
//     }
//     public String getMeAPen(int cost){
//         if(cost >= 10){
//             return "pen";
//         } else{
//             return "nothing";
//         }
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Computer obj = new Computer();
//         obj.getMusic();
//         String r1 = obj.getMeAPen(2);
//         System.out.println(r1);
//     }
// }


//array
// public class Demo{
//     public static void main(String args[])
//     {
//         int nums[] = {1,2,2,8};
//         nums[1] = 8;
//         System.out.println(nums[0]);
//         System.out.println(nums[1]);
//     }
// }

// public class Demo{
//     public static void main(String args[])
//     {
//         int nums[] =new int[4];
//         nums[0] = 1;
//         nums[1] = 2;
//         nums[2] = 2;
//         nums[3] = 8;
//         System.out.println(nums[0]);
//         System.out.println(nums[1]);
//         System.out.println(nums[2]);
//         System.out.println(nums[3]);
//     }
// }


// public class Demo{
//     public static void main(String args[])
//     {
//         int nums[] =new int[4];
//         nums[0] = 1;
//         nums[1] = 2;
//         nums[2] = 2;
//         nums[3] = 8;
//         for(int i=0; i<=4; i++){
//         System.out.println(nums[i]);
//         }
//     }
// }


// public class Demo
// {
//     public static void main(String args[])
//     {
//         int nums[][] = new int[3][4];
//         for(int i=0; i<3; i++){
//             for(int j=0; j<4; j++){
//                 nums[i][j] = (int)(Math.random()* 10);
//                 System.out.print(nums[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }


// //jagged array
// public class Demo
// {
//     public static void main(String args[])
//     {
//         int nums[][] = new int[3][];
//         nums[0] = new int[3];
//         nums[1] = new int[4];
//         nums[2] = new int[2];

//         for(int i=0; i<nums.length; i++){
//             for(int j=0; j<nums[i].length; j++){
//                 nums[i][j] = (int)(Math.random()*10);
//             }
//         }

//         for(int n[]: nums){
//             for(int m: n){
//                 System.out.print(m + " ");
//             }
//             System.out.println();
//         }
//     }
// }


// //special loop
// public class Demo
// {
//     public static void main(String args[]){
//         int nums[] = new int[4];
//         nums[0] = 1;
//         nums[1] = 2;
//         nums[2] = 2;
//         nums[3] = 8;

//         for(int n : nums){
//             System.out.println(n);
//         }

//     }
// }


// //new objects
// class Student {
//         int rollno;
//         String name;
//         int marks;
// }

// public class Demo {
//     public static void main (String args[]) {
//        Student s1 = new Student();
//        s1.rollno = 28;
//        s1.name = "babi";
//        s1.marks = 100;
 
//        Student s2 = new Student();
//        s2.rollno = 12;
//        s2.name = "kavya";
//        s2.marks = 99;
       
//        Student s3 = new Student();
//        s3.rollno = 1228;
//        s3.name = "babikavya";
//        s3.marks = 143;

//        Student students[] = new Student[3];
//         students[0] = s1;
//         students[1] = s2;
//         students[2] = s3;

//         // for (int i = 0; i < students.length; i++) {
//         //     System.out.println(students[i].name + " : " + students[i].rollno);
//         // }

//         for(Student stu: students){
//             System.out.println(stu.name + " : " + stu.rollno);
//         }
//     }
// }


//using string
// public class Demo {
//     public static void main(String args[]){
//         String name = "Babi";
//         name = name + " I Miss You So Much";
//         System.out.println(name);
//     }
// }


// public class Demo {
//     public static void main(String args[]){
//         String name = new String("babi");
//         System.out.println("I miss you " + name);
//     }
// }

//bufferString
// public class Demo {
//     public static void main(String args[]){
//        StringBuffer sb = new StringBuffer("Babii");
//        System.out.println(sb.capacity());
//         System.out.println(sb.length());
//         sb.append(" reddy");
//         sb.deleteCharAt(4);
//         System.out.println(sb);
//     }
// }

//static a comman variable for all objects
// class Mobile
// {
//     String brand;
//     int price;
//     static String name;

//     public void show(){
//         System.out.println(brand + " : " + price + " : " + name);
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Mobile obj1 = new Mobile();
//         obj1.brand = "smartphone";
//         obj1.price = 28000;
//         Mobile.name ="realmepro";
//         // obj1.name ="realmepro";

//         Mobile obj2 = new Mobile();
//         obj2.brand = "smartmobile";
//         obj2.price = 12000;
//         // obj2.name ="samgsung";
//         Mobile.name ="samgsung";

//         // obj1.name ="babiphone";
//         Mobile.name ="babiphone";

//         obj1.show();
//         obj2.show();
//     }
// }


// class Human {
//     int age;
//     String name;
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Human obj = new Human();
//         obj.age = 21;
//         obj.name = "babi";

//         System.out.println(obj.age + ": " + obj.name);
//     }
// }



// class Human {
//     private int age =21;
//     private String name = "babi";

//     public int getAge(){
//         return age;
//     }
//     public String getName(){
//         return name;
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Human obj = new Human();
//         // obj.age = 21;
//         // obj.name = "babi";

//         System.out.println(obj.getAge() + ": " + obj.getName());
//     }
// }

// class Human {
//     private int age =21;
//     private String name = "babi";

//     public int getAge(){
//         return age;
//     }
//     public String getName(){
//         return name;
//     }
//     public void setAge(int a){
//         age = a;
//     }
//     public void setName(String n){
//         name = n;
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Human obj = new Human();
//         // obj.age = 21;
//         // obj.name = "babi";
//         obj.setAge(1228);
//         obj.setName("kavyababi");

//         System.out.println(obj.getAge() + ": " + obj.getName());
//     }
// }

//this
// class Human {
//     private int age =21;
//     private String name = "babi";

//     public int getAge(){
//         return age;
//     }
//     public String getName(){
//         return name;
//     }
//     public void setAge(int age){
//        this.age = age;
//     }
//     public void setName(String name){
//        this.name = name;
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Human obj = new Human();
//         // obj.age = 21;
//         // obj.name = "babi";
//         obj.setAge(1228);
//         obj.setName("kavyababi");

//         System.out.println(obj.getAge() + ": " + obj.getName());
//     }
// }



// class Human {
//     private int age;
//     private String name;

//     public Human() { //default constructor
//         age = 1228;
//         name = "babiammu";
//     }

//     public int getAge(){
//         return age;
//     }
//     public String getName(){
//         return name;
//     }
//     public void setAge(int age){
//        this.age = age;
//     }
//     public void setName(String name){
//        this.name = name;
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Human obj = new Human();
       

//         System.out.println(obj.getAge() + ": " + obj.getName());
//     }
// }


// class Human {
//     private int age;
//     private String name;

//     public Human() {
//         age = 22;
//         name = "kavya";
//     }

//     public Human(int a, String n) {
//         age = a;
//         name = n;
//     }

//     public int getAge(){
//         return age;
//     }
//     public String getName(){
//         return name;
//     }
//     public void setAge(int age){
//        this.age = age;
//     }
//     public void setName(String name){
//        this.name = name;
//     }
// }

// public class Demo
// {
//     public static void main(String args[])
//     {
//         Human obj = new Human();
//         Human obj1 = new Human(21, "babiammu");
       
//         System.out.println(obj.getAge() + ": " + obj.getName());
//          System.out.println(obj1.getAge() + ": " + obj.getName());
//     }
// }



// class Calc {
//  public void show(){
//     System.out.println("in calc show");
//  }
//  public void add(int a, int b){
//     System.out.println(a+b);
//  }
// }

// public class Demo {
//     public static void main(String args[]) {
//         Calc obj = new Calc();
//         obj.show();
//         obj.add(12, 28);
//     }
// }




//<--- using Run Time Polymarphism --->
// class A {
//  public void show(){
//     System.out.println("in A show");
//  }
// }
// class B extends A {
//     public void show(){
//     System.out.println("in B show");
//  }
// }

// class C extends A {
//     public void show(){
//     System.out.println("in C show");
//  }
// }

// public class Demo {
//     public static void main(String args[]) {
//         A obj = new A();
//         obj.show();
        
        
//         obj = new B();
//         obj.show();

//         obj = new C();
//         obj.show();
//     }
// }
