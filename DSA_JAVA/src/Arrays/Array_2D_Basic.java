package Arrays;

import java.util.Scanner;

public class Array_2D_Basic {
    public static void main(String[] args) {
        
        //input and output 2-D array
        Scanner sc = new Scanner(System.in);
        
         System.out.println("Enter Rows");
          int rows = sc.nextInt();
          
          System.out.println("Enter cols");
          int cols = sc.nextInt();
          
          int arr[][] = new int[rows][cols];
          
          //input of an array
          System.out.println("Enter elements according your rows & cols :-");
          for(int i=0;i<rows;i++){
              for(int j=0;j<cols;j++){
                   arr[i][j] = sc.nextInt();
              }
          }
          
          //outpur of an array
          System.out.println("Your array is :-");
          for(int i=0;i<rows;i++){
              for(int j=0;j<cols;j++){
                  System.out.print(arr[i][j]+" ");
              }
              System.out.println();
          }
          
    }
}
