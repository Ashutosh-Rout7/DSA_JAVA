package recursions;

public class Sum_Natural {
    public static void printSum(int i,int n,int sum){
        if(i == n){
            sum=sum+i;
            System.out.println(sum);
            return;
        }
        sum=sum+i;
        printSum(i+1, n, sum);
        //no value return just return cursor
    }
    
    public static void main(String[] args) {
        printSum(1,3,0);
    }
}
