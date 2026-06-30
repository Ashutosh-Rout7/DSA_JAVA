package strings;
import java.util.*;

public class Valid_Anagram {
    public static void main(String[] args) {
        
        String str1 ="car";
        String str2 ="rac";
        
        
        char[] s1=str1.toCharArray();
         Arrays.sort(s1);
         
         char[] s2=str2.toCharArray();
         Arrays.sort(s2);
         
         if (str1.length() != str2.length()) {
            System.out.println("No");
            return;
        }
         
        if(Arrays.equals(s1, s2)){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    }
}
