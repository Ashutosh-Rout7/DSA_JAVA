package recursions;

public class Factorial {

    public static int factorial(int n){
        if(n==1 || n==0){
            return 1;
        }
        
      int fib_nm1 = factorial(n-1);
        int fib = n*fib_nm1;
        return fib;  //value return
    }
    public static void main(String[] args) {
       int fibvalue =  factorial(4);
        System.out.println(fibvalue);
    }
}
