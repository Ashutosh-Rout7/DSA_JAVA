package LInkedlist;

public class SinglyMain1 {
    public static void main(String[] args) {
        Singly_LL1 sll = new Singly_LL1();
        sll.addLast(10);
        sll.addLast(20);
        sll.addLast(30);
        sll.addLast(40);
        sll.addLast(50);
        sll.addLast(60);
        
        sll.display();
        System.out.println("=====================================");
        sll.removeLast();
        sll.display();
        
    }
    
    
    //void addfirst()
    //void removefirst()
    //void addmiddle()
    //void removemiddle()
}
