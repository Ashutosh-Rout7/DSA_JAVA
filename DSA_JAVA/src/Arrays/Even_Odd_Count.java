package Arrays;

public class Even_Odd_Count {
    public static void main(String[] args) {
        
        int arr[]={2,3,4,7,8,5,6};
        
        int Eventcount = 0;
        int Oddcount = 0;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2 == 0){
                Eventcount++;
            }
            else{
                Oddcount++;
            }
        }
        System.out.println("Even no present "+Eventcount);
        System.out.println("ODD no present "+Oddcount);
    }
}
