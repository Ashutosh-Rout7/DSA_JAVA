package recursions;

public class Recursion1 {
    
    public static void printNum(int n){
        
        if(n==0){  //base case
            return;
        }
        System.out.println(n);
        printNum(n-1);  //recursion
    }
    
    public static void main(String[] args) {
        int n = 5;
        printNum(n);
    }
}
