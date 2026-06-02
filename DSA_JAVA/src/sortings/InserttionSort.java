package sortings;

public class InserttionSort {
    public static void main(String[] args) {
        //Take second element and compare with previous 
          //if previous>second then replace its position
          
          int arr[]={30,10,80,5,20};
          for(int i=1;i<arr.length;i++){
              
              int temp=arr[i]; //10-->1
              int j=i-1;      //0
              
              while(j>=0 && arr[j]>temp  ){
                  arr[j+1]=arr[j];
                  j--;
              }
              arr[j+1]=temp;
          }
          for(int data:arr){
              System.out.print(data+" ");
          }
    }
}
