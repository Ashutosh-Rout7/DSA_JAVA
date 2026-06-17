package LInkedlist;

public class DoublyMain1 {
    public static void main(String[] args) {
        Doubly_LL1 ll = new Doubly_LL1();
        ll.add(10);
        ll.add(20);
        ll.add(30);
        ll.add(40);
        
        ll.show();
        System.out.println("\n");
        ll.backShow();
    }
}
