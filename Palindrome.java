// public class Palindrome {
//     public static void main(String args[]){
//         String str = "racecar";
//         boolean flag = true;
//         String[] word= str.split("");
//         for(int i=0; i<word.length; i++){
//             if(!word[i].equals(word[word.length-1-i]))
//             flag = false;
//         }
//             if(flag) 
//                 System.out.println("palindrome");
//             else
//             System.out.println("is not palindrome");
//     }
// }


// public class Palindrome {
//     public static void main(String args[]){
//         String str = "she am i";
//         boolean flag = true;
//         String[] word= str.split("");
//         for(int i=0; i<word.length; i++){
//             if(!word[i].equals(word[word.length-1-i]))
//             flag = false;
//         }
//             if(flag) 
//                 System.out.println("palindrome");
//             else
//             System.out.println("is not palindrome");
//     }
// }



public class Palindrome {
    public static void main(String args[]) {
        String word = "mom";
        boolean flag = true;
        for(int i=0; i<word.length()/2; i++){
            if(word.charAt(i)!=word.charAt(word.length()-i-1)){  //3-0-1=2 ; 2 =last "m"; so its equal 
               flag = false;
            }
        }
         if(flag) 
         System.out.println(word + " is a Palindrome");
         else
         System.out.println("is not a palindrome");
    }
}

