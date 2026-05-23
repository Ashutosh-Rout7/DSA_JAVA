package Arrays;


public class SortedOrNot {
    public static void main(String[] args) {
        
        int arr[] ={10,2,3,4,5};
        boolean isSorted = false;
         for(int i=0;i<arr.length-1;i++){
             if(arr[i]<arr[i+1]){
                 isSorted=true;
             }
             else{
                 isSorted=false;
                 break;
             }
         }
         if(isSorted){
             System.out.println("Array is sorted");
         }
         else{
             System.out.println("Array is not sorted");
         }
    }
}
