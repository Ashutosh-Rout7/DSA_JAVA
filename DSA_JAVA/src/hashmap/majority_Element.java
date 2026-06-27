package hashmap;
import java.util.*;

public class majority_Element {
    public static void main(String[] args) {
     //  System.out.println(map.get(1)); //return value

          int nums[]={1,2};
          
          //create Hashmap
          HashMap<Integer,Integer> map = new HashMap<>();
          
          //calculate frequency
          for(int i=0;i<nums.length;i++){
              if(map.containsKey(nums[i])){  //key already exist  //return true/false
                  map.put(nums[i],map.get(nums[i])+1);
              }
              else{
                  map.put(nums[i],1);
              }
          }
          
          
          for(int key : map.keySet()){
              if(map.get(key)> nums.length/3){
                  System.out.println(key);
              }
          }
    }
}
