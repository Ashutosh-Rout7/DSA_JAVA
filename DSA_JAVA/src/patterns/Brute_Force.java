package patterns;

public class Brute_Force {
    public static void main(String[] args) {
         //Two Sum problems:-
         
         int arr[]={3,6,5,7,4};
         int sum=0;
         int target=10;
         boolean found=false;
         
         for(int i=0;i<arr.length-1;i++){
             for(int j=i+1;j<arr.length;j++){
                 if(arr[i]+arr[j] == target){
                     System.out.println("Element found at position "+i+" "+j);
                     found=true;
                 }
             }
//             if(found)
//             {
//              break;
//             }
         }
         
    }
}
