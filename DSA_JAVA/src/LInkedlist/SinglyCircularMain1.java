package LInkedlist;

public class SinglyCircularMain1 {
    public static void main(String[] args) {
        SinglyCircular_LL1 dcll1= new SinglyCircular_LL1();
        dcll1.addLast(10);
        dcll1.addLast(20);
        dcll1.addLast(30);
        dcll1.addLast(40);
        
        dcll1.display();
        
        System.out.println("==========================");
        dcll1.removeFirst();
        dcll1.display();
    }
}
