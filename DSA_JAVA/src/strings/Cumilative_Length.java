package strings;

import java.util.Scanner;

public class Cumilative_Length {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
         System.out.println("Enter size of your String");
          int size = sc.nextInt();
        String arr[] = new String[size];
        
        int tolength = 0;
        System.out.println("Enter your Strings");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.next();
            tolength = tolength+arr[i].length();
        }
        System.out.println("Length is "+tolength);
    }
}
