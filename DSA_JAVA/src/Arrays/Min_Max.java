package Arrays;

public class Min_Max {
    public static void main(String[] args) {
        //findout min from given array
        int arr[] = {5,8,2,10,1,40,0,66,37,102};
         
           int min = arr[0];
           for(int i=0;i<arr.length;i++){
               if(min>arr[i]){
                   min=arr[i];
               }
           }
           System.out.println("minimum is "+min);
           
           //findout max from given array
           int max = arr[0];
           for(int i=0;i<arr.length;i++){
               if(max<arr[i]){
                   max=arr[i];
               }
           }
           System.out.println("maximum is "+max);
    }
}
