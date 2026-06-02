package sortings;

public class SelectionSort {
    public static void main(String[] args) {
        
        //Take first Element and compare wih right side elements
           //find minimum element then swap
       //pass executes = n times/array length  
       //inner loop used to check smallest element
       
       int arr[]={49,74,25,36,88,18,31};
       int temp;
       for(int i=0;i<arr.length;i++){
           
           int min=i;
           for(int j=i+1;j<arr.length;j++){
               if(arr[min]>arr[j]){
                   min=j;
               }
           }
           temp=arr[min]; 
           arr[min]=arr[i];
           arr[i]=temp;
       }
       
       for(int data:arr){
           System.out.print(data+" ");
       }
    }
}
