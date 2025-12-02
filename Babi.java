// public class Babi {
//     public static void main(String args[]){
//         int num = 12;
//         num = 28;
//         System.out.println(num);
//     }
// }

//<--- USING FINAL TO VARIABLE --->

// public class Babi {
//     public static void main(String args[]){
//         final int num = 12;
//         num = 28;
//         System.out.println(num);
//     }
// }

//<--- USING FINAL TO METHOD --->

//  class Calc {
//     public final void show(){
//         System.out.println("my class");
//     }
//  }

//  class AdvCalc extends Calc {
//     public void show(){
//         System.out.println("extended class");
//     }
//  }

// public class Babi {
//     public static void main(String args[]) {
//         AdvCalc obj = new AdvCalc();
//         obj.show();
//     }
// }


// //<--- USING toString() METHOD --->
// class Laptop {
//     String model;
//     int price;

//     public String toString(){
//         return  model + " : " + price;
//     }
// }

// public class Babi {
//     public static void main(String args[]){
//         Laptop obj = new Laptop();
//         obj.model = "windows";
//         obj.price = 1228;

//         System.out.println(obj);
//     }
// }

 //<--- USING equals() METHOD --->
class Laptop {
    String model;
    int price;

    public String toString(){
        return  model + " : " + price;
    }
    public boolean equals(Laptop that){
        return this.model.equals(that.model) && this.price == that.price;
    }
}

public class Babi {
    public static void main(String args[]){
        Laptop obj1 = new Laptop();
        obj1.model = "windows";
        obj1.price = 1228;

         Laptop obj2 = new Laptop();
        obj2.model = "windows";
        obj2.price = 1228;

        boolean result = obj1.equals(obj2);

        System.out.println(result);
    }
}