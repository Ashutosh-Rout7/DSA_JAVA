package hashmap;
import java.util.*;

public class Duplicate_Element {
    public static void main(String[] args) {
        
        int arr[]={1,3,4,2,2};
        
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        
        for(int keys :map.keySet()){
            if(map.get(keys)>=2){
                System.out.println("Duplicate Element: "+map.get(keys));
            }
        }
       
    }
}
