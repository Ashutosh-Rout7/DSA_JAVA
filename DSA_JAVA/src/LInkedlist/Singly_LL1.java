package LInkedlist;

public class Singly_LL1 {
    //inner class
    class Node   
    {
        int data;
        Node next;
        
        Node(int data){
            this.data = data;
            next=null;
        }
    }
    
    Node head;  //object reference fields default to null.
    Node tail;
    
    public void addLast(int data)
    {
        Node newNode = new Node(data);
        if(head == null){
            head=newNode;
            tail=newNode;
           return;
        }
        tail.next=newNode;  //You are changing the actual chain
        tail=newNode;
    }
    
    void display()
    {
        //print all elements
        Node tempNode = head;  //for traversing
        
        if(tempNode == null){
            System.out.println("Singly LinkedList is Empty");
        }
        while(tempNode !=null){
            System.out.println(tempNode.data);
            tempNode=tempNode.next;
        }  
    }
    
    void removeLast(){
        if(head == null){
            System.out.println("Singly LinkedList is Empty we cant remove element");
            return;
        }
        if(head.next == null){
            head=null;
            tail=null;
            return;
        }
        Node tempNode = head;
        while(tempNode.next !=tail){
            tempNode=tempNode.next;  //Move tempNode to the next node.  --->one line
                                           //It only changes the variable tempNode
        }                             //Node nextNode = tempNode.next;
                                      //tempNode = nextNode;
        tempNode.next=null;
        tail=tempNode;
    }
}
