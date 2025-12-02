import java.util.Arrays;

public class Anagram {
    public static void main(String args[]) {
        String w1 = "spot";
        String w2 = "pots";
        if(w1.length()!=w2.length())
        System.out.println(w1 + " " +w2 + " are not anagrams");
     else {
        char[] c1 = w1.toLowerCase().toCharArray();
        char[] c2 = w2.toLowerCase().toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        if(Arrays.equals(c1,c2))
        System.out.println(w1 + " " +w2 + " are anagrams");
        else
         System.out.println("not anagram");
}
    }
}

