package strings;
import java.util.*;

public class Vowels_Consonants {
    public static void main(String[] args) {
        
        String str="amit";
        
         ArrayList<Character> vowels = new ArrayList<>();
         ArrayList<Character> consonants = new ArrayList<>();
         
         for(int i=0;i<str.length();i++){
             if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u'){
                 vowels.add(str.charAt(i));
             }
             else{
                 consonants.add(str.charAt(i));
             }
         }
         
         System.out.println("vowels are "+vowels);
          System.out.print("constants are "+consonants);
          System.out.println();
    }
}
