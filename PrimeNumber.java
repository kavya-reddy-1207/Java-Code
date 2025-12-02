// public class PrimeNumber
// {
//     public static void main(String args[])
//     {
//         int n = 6;
//         boolean flag = true;
//         for(int i =2; i<=Math.sqrt(n); i++){
//             if(n%i==0){
//             flag = false;
//             break;
//             }
//         }
//             if(flag){
//                 System.out.println(n +" is a prime number");
//             } else {
//                 System.out.println(n +" is not a prime number");
//             }
//         }
// }



// public class PrimeNumber
// {
//     public static void main(String args[]){
//         for(int i=1; i<=100; i++){
//             if(isPrime(i))
//             System.out.print(i + ", ");
//         }
//     }
//     public static boolean isPrime(int n)
//     {
//         boolean flag = true;
//         if(n<=1) //here prime number start fron 2 so 2 is not less than 1 so flag is not false
//         flag = false;
        
//         for(int i =2; i<=Math.sqrt(n); i++){
//             if(n%i==0)
//             flag=false;
//         }
//         return flag;
//     }
// }


public class PrimeNumber
{
    public static void main (String args[])
    {
        for(int i=1; i<100; i++){
            if(isPrime(i))
            System.out.print(i + ", ");
        }
    }
    public static boolean isPrime(int n){
        boolean flag = true;
            if(n<=1)
            flag = false;
             for(int i=2; i<=Math.sqrt(n); i++){
                if(n%i==0)
                flag = false;
        }
        return flag;
    }
}