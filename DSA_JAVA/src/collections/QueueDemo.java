package collections;
import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new PriorityQueue<>();
        queue.add(50);
         queue.add(60);
          queue.add(70);
          
          System.out.println(queue);
          
          queue.remove();
          System.out.println(queue);
    }
}
