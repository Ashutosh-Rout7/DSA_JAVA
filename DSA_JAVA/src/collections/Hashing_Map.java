package collections;
import java.util.*;

//unorder map
public class Hashing_Map {
    public static void main(String[] args) {
        
        //country - population
        HashMap<String,Integer> map = new HashMap<>();
       
        map.put("India",120);
        map.put("USA",30);
        map.put("China",150);
        
        
        System.out.println(map);
        map.put("China",180);  //override 180 upon 150
        System.out.println(map);
        
        //search
        if(map.containsKey("China")){
            System.out.println("Key Present in the map");
        }
        else{
            System.out.println("Key is not Present in the map");
        }
        
        System.out.println(map.get("China"));  //key exist
        System.out.println(map.get("Uk"));
        
        //Iteration-1
        for(Map.Entry<String,Integer> e : map.entrySet()){
             //System.out.print(e.getKey()+" "+e.getValue()+" ");
              System.out.print(e+" ");
        }
        System.out.println("");
        //Iteration-2
        Set<String> keys = map.keySet();
        for(String key:keys){
            System.out.print(key+""+ map.get(key)+" ");
        }
        System.out.println("");
        
        
        //remove pair
        map.remove("China"); 
        System.out.println(map);
    }
}
