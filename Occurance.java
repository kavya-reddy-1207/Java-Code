// import java.util.*;

// public class Occurance {
//     public static void main(String args[]) {
//         String str = "Kavya is girl and Babi is Boy";
//       Map<String, Integer> map = new HashMap<>();
//         String[] words = str.split(" ");
//         //count the frequency of each word in an array
//         for(String word : words){
//             map.put(word, map.getOrDefault(word, 0)+1);
//         }
//         map.forEach((k,v)->
//         System.out.println(k + "repeated count: " + v + ""));
//     }
// }

// import java.util.*;

// public class Occurance
// {
//     public static void main(String args[]) 
//     {
//         String str = "Kavya is A girl and Babi is boy";
//         Map<String , Integer>map = new HashMap<>();
//         String[] words = str.split(" ");

//         for(String word : words){
//             map.put(word, map.getOrDefault(word,0)+1);
//         }
//         map.forEach((k,v)->
//         System.out.println(k+ "repeated occurance is: " + v));
//     }
// }


import java.util.*;

//DuplicateCharacter
// public class Occurance
// {
//     public static void main(String args[]) 
//     {
//        String str = "Alice is a girl abd Bob is boy and Both are Students";
//        str = str.toLowerCase();
//        char[] chars = str.toCharArray();
//        Map<Character , Integer>map = new HashMap<>();
       
//        for(char ch : chars){
//         if(ch != ' '){
//             map.put(ch, map.getOrDefault(ch, 0)+1);
//         }
//        }
//        int nonRepeatedCount = 0;
//        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//         char key = entry.getKey();
//         int count = entry.getValue();
//         if(count > 1) {
//             System.out.println("'" + key +"'" +" is repeated " + count + " times");
//         }
//         else {
//             nonRepeatedCount++;
//         }
//        }
//        //if all chars are unique
//        if(nonRepeatedCount == map.size()){
//        System.out.println("No character is repeated/duplicated");
//        }
//     }
// }


// public class Occurance {
//     public static void main(String args[]) {
//         String str = "Alice is a girl and Bob is a boy and Both are Students";
//         str = str.toLowerCase();
//         char[] chars = str.toCharArray();
//         Map<Character, Integer>map = new HashMap<>();
//         for(char ch : chars) {
//             if(ch !=' '){
//                 map.put(ch, map.getOrDefault(ch, 0)+1);
//                 int nonRepeatedCount = 0;
//             }
//         }
//         for(Map.Entry<Character, Integer> entry: map.entrySet()){
//          char key = entry.getKey();
//         int count = entry.getValue();    
//         if(count > 1) {
//             System.out.println("'" + key + "'" + " is repeated" + count + " times");
//         } else {
//             nonRepeatedCount++;
//         }
//         }
//          if(nonRepeatedCount == map.size()){
//         System.out.println("no character is duplicate or repeated");
//     }
//         }
// }


// //reversed string for each word
// public class Occurance {
//     public static void main(String args[]){
//         String inp = "Babi is my brother";
//         String[] words = inp.split(" ");
//         String result = "";
//         for(String word : words) {
//             String output = "";
//             for(int i=0; i<word.length(); i++){
//                 output +=word.charAt(word.length()-1-i);
//             }
//             result +=output +" ";
//         }
//         System.out.println(result.trim());
//     }
// }


public class Occurance {
    public static void main(String args[]) {
        String str = "i love my brother";
        String[] words = str.split(" ");
        String result = "";
        for(int i=0; i<words.length; i++){
        result +=words[words.length-1-i];   
        }
        System.out.println(result.trim());
    }
}