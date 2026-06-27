package collections;
import java.util.*;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new  Stack<>();
        stack.add(10);
        stack.add(20);
        stack.add(30);
        
        System.out.println(stack);
        
        stack.remove(0);
         System.out.println(stack);
    }
}
