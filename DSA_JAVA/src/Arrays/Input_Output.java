package Arrays;

import java.util.Scanner;

public class Input_Output{
    public static void main(String[] args) {
       //take input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name digits");
         int n = sc.nextInt();
        String arr [] = new String[n];
        System.out.println("enter your name");
        for(int i=0;i<n;i++){
            arr[i]=sc.next();
        }
        
        //your name
        System.out.print("your name: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}
