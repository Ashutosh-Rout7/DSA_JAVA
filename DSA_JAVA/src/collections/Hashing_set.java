package collections;
import java.util.*;

//unorder set
public class Hashing_set {
    public static void main(String[] args) {
        //creating
        HashSet<Integer> set = new HashSet<>();
        
        //insert
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);
        
        System.out.println(set);
        
        //search --contains
        if(set.contains(10)){
            System.out.println("set contains 10");
        }
        if(!set.contains(60)){
            System.out.println("does not contain");
        }
        
        //delete
        set.remove(10);
        if(!set.contains(10)){
            System.out.println("we deleted 10");
        }
        
        //size
        System.out.println("size of set is "+set.size());
        
        //Iterator-->
          //hasNext()-- return true/false if next element exist
          //next() --point to next element
        Iterator it = set.iterator();
        
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
