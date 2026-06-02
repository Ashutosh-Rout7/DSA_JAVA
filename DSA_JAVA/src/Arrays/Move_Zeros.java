package Arrays;

public class Move_Zeros {
    public static void main(String[] args) {
        
        //use worst case-O(n*n)
        int arr[]={0,0,3,0,5,6,0,7,2,0};
        int n=arr.length;
       for(int i=0;i<n;i++){
           if(arr[i]==0){
               int temp=arr[i];
               for(int j=i;j<n-1;j++){
                   arr[j]=arr[j+1];
               }
               arr[n-1]=temp;
               i--;
               n--;
           }
       }
       for(int result:arr){
           System.out.print(result+" ");
       }
        
    }
}
