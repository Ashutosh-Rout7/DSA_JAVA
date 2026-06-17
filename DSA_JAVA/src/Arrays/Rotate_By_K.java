package Arrays;

public class Rotate_By_K {
    public static void main(String[] args) {
        
        //worst case
        int arr[]={1,2,3,4};
        int n=arr.length;
        int k2=2;
        for(int i=1;i<=k2;i++){
            for(int j=0;j<n;j++){
                if(arr[j]==arr[n-1]){
                    int temp=arr[n-1];
                    
                    for(int k=n-2;k>=0;k--){
                        arr[k+1]=arr[k];
                    }
                    arr[0]=temp;
                }
            }
        }
        
        for(int data:arr){
            System.out.print(data);
        }
    }
}
