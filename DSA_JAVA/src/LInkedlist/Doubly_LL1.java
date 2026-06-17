package LInkedlist;

public class Doubly_LL1 {
    
    class Node
    {
        int data;
        Node previous;
        Node next;
        
        Node(int data){
            this.data=data;
            previous=null;
            next=null;
        }
    }
    
    Node head;
    Node tail;
    
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head=newNode;
            tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.previous=tail;
        tail=newNode;
    }
    
    public void show(){
        Node tempNode = head;
        
        if(tempNode == null){
            System.out.println("No data");
        }
        while(tempNode != null){
            System.out.print(" "+tempNode.data);
            tempNode=tempNode.next;
        }
    }
    
    public void backShow(){
        Node tempNode = tail;
        
        while(tempNode !=null){
            System.out.print(" "+tempNode.data);
            tempNode=tempNode.previous;
        }
    }
}
