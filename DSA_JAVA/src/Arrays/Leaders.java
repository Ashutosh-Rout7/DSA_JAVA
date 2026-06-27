package Arrays;
import java.util.*;

public class Leaders {
    public static void main(String[] args) {
        
        int arr[]={16,17,4,3,5,2};
        HashSet<Integer> set = new HashSet<>();
        
        //brute force
        int len =arr.length;

        for(int i=0;i<len;i++){
            
            boolean ismax=true;
            
            for(int j=i+1;j<len-1;j++){
                if(arr[j]>arr[i]){
                    ismax=false;
                    break;
                }
            }
            if(ismax){           
             set.add(arr[i]);
            }
        }
        
        System.out.print(set+" ");
    }
}

/*
        int max = arr[arr.length - 1];
        list.add(max);

        for(int i = arr.length - 2; i >= 0; i--) {

            if(arr[i] > max) {
                list.add(arr[i]);
                max = arr[i];
            }
        }

        Collections.reverse(list);

        System.out.println(list);
*/