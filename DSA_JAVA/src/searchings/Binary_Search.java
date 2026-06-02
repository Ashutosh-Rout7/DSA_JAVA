package searchings;

public class Binary_Search {
    public static void main(String[] args) {
        
        int arr[]={10,20,30,40,50,60};
        int li=0;
        int hi=arr.length-1;  
        int Element = 50;
        
        while(li<=hi){
             int mi=(li+hi)/2;
            if(arr[mi] == Element){
                System.out.println("element found at index "+mi);
                break;
            }
            if(Element<arr[mi]){
                hi=mi-1;
            }
            else{
                li=mi+1;
            }
        }
    }
}
