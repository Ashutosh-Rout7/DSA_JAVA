package patterns;

public class Kadanes_algo {
    public static void main(String[] args) {
        
        int arr[]={2,-3,5,-8,10,-6};
        int max=Integer.MIN_VALUE;
        int TotalSum=0;
        
        for(int i=0;i<arr.length;i++){
            TotalSum=TotalSum+arr[i];
            if(TotalSum>max){
                max=TotalSum;
            }
            if(TotalSum<0){
                TotalSum=0;
            }
        }
        System.out.println(max);
    }
}
