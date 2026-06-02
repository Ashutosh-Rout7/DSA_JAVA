package sortings;

public class Bubblesort {
    public static void main(String[] args) {
        
        //total no of pass = n-1
        //used for small list
        //outer loop for pass & inner loop for comparing adjecent
        //(larger no goes to end of the array)
        int arr[]={55,32,44,25,16};
        int leng=arr.length;
        int temp;
        for(int i=1;i<leng;i++){
            for(int j=0;j<leng-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
       // System.out.println(leng);
        //print the array
        for(int no:arr){
            System.out.print(no+" ");
        }
    }
}
