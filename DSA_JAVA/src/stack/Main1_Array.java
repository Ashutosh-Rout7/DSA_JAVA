package stack;

public class Main1_Array {
    public static void main(String[] args) {
        Stack1_array s1= new Stack1_array(6);
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.push(50);
        s1.push(60);
        
         s1.traverse();
         System.out.println("");
         System.out.println("POP "+s1.pop());
        
           s1.traverse();
           System.out.println("");
           System.out.println("PEAK "+s1.peak());
    }
}
