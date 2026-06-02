package strings;

import java.util.Scanner;

public class Email_Slash {
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        String newstr = "";
        System.out.println("Enter Email");
        String str = sc.next();
        
        for(int i=0;i<str.length();i++){
             if(str.charAt(i) == '@'){
               break;
          }
           else{
                newstr = newstr+str.charAt(i);
            }
        }
        System.out.println("Your Email name is "+newstr);
    }
}
