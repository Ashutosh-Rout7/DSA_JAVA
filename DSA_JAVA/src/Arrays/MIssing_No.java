package Arrays;

public class MIssing_No {
    public static void main(String[] args) {
        
        int arr[]={1,2,4,5};     
        
        for(int i=0;i<arr.length-1;i++){
            int p1=i;
            int p2=i+1;
            
            if(arr[p2]-arr[p1] !=1){
                System.out.println(arr[p1]+1);
                return;
            }
        }
    }
}
