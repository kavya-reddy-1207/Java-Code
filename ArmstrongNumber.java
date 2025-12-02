// public class ArmstrongNumber
// {
//     public static void main(String args[])
//     {
//         int OriginalNumber = 153;

//         //calculate the digits count
//         int digitsCount = 0;
//         int Number = OriginalNumber;
//         while(Number != 0){ //here we are checking if not equal 
//             Number/=10;  //153/10 = 15.3 so its not equal then the count it at fiest 
//             ++digitsCount; //1; 15/10 =1.5 ; sec count 1; 1/10 = 0; 3rd count 1 =3
//         }
//         Number = OriginalNumber;
//         int result = 0;
//         while(Number !=0){
//             int lastDigit = Number%10;
//             result +=Math.pow(lastDigit, digitsCount);
//             Number/=10;
//         }
//          if(result == OriginalNumber)
//          System.out.println(OriginalNumber + " is an ArmStrong Number");
//          else
//          System.out.println(OriginalNumber + " is not an ArmStrong Number");
//     }
// }


// public class ArmstrongNumber {
//     public static void main(String args[]) {
//         int OriginalNumber = 128;
//         int digitsCount = 0;
//         int Number = OriginalNumber;
//         while(Number !=0){
//             Number/=10;
//             ++digitsCount;
//         }
//         Number = OriginalNumber;
//         int result = 0;
//         while(Number !=0){
//             int lastDigit = Number % 10; // 128%10 = 8 ;12%10 =2 ;1%10=1
//             result += Math.pow(lastDigit, digitsCount); //now the total is 521 
//             //8 * 3 = 8*8*8=512
//             //2*3 = 2*2*2 = 8
//             //1*1*1 =1
//             Number/=10; //128/10; 12/10 then again goes to to last digit  1/10
//         }
//         if(result == OriginalNumber)
//         System.out.println(OriginalNumber + " is an Armstrong number");
//         else
//          System.out.println(OriginalNumber + " is not an Armstrong number");
//     }
// }


// public class ArmstrongNumber {
//     public static void main(String args[]) {
//         System.out.println("Armstrong numbers from 1 to 1000 are:");
//         for(int i=1; i<=1000; i++){
//             if(isArmstrong(i)){
//               System.out.print(i + " ,");
//             }
//         }
//     }
//     public static boolean isArmstrong(int num){
//         int Original = num;
//         int digitsCount = 0;
//         int temp = num;
//         while(temp !=0){
//             temp/=10;
//             digitsCount++;
//         }
//         temp=num;
//         int sum =0;
//         while(temp !=0){
//             int lastDigit = temp % 10;
//             sum +=Math.pow(lastDigit, digitsCount);
//             temp/=10;
//         }
//         return sum == Original;
//     }
// }


//count for nos 100-500
public class ArmstrongNumber 
{
    public static void main(String args[]) 
    {
        System.out.print("printing the Armstrong numbers from 100 to 500:");
        int count = 0;
        for(int i=100; i<=500; i++){
            if(isArmstrong(i)){
                System.out.print(i + ", ");
                count ++;
            }
        }
        System.out.println();
        System.out.println("total armstrong nos count from 100 t0 500 is:: " + count);
    }
        public static boolean isArmstrong(int num) {
            int Original = num;
            int digitsCount = 0;
            int temp = num;
            while(temp != 0){
                temp/=10;
                digitsCount++;
            }
            temp = num;
            int sum = 0;
            while(temp !=0){
                int lastDigit = temp % 10;
                sum +=Math.pow(lastDigit, digitsCount);
                temp/=10;
            }
            return sum == Original;
        }
    }
