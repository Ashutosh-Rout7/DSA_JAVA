package patterns;

public class Two_Pointers {
    public static void main(String[] args) {
        //only applied on sorted array & Linear data structures
        
        //Two sum:-
        int arr[]={2,4,5,8,10};
        int left=0;
        int right=arr.length-1;
        int target=10;
        boolean found=false;
        while(left<right){
            if(arr[left]+arr[right] == target){
               found=true;
            }
            else if(left>target){
                left++;
            }
            else{
                right--;
            }
            if(found){
             break;
         }
        }
         
         System.out.println("Element found at index ("+left+","+right+")");
    }
}
