package LInkedlist;

public class SinglyCircular_LL1 {
    class Node{
        int data;
        Node next;
        
        Node(int data){
            this.data=data;
            next=null;
        }
    }
    
    Node head;
    Node tail;
    
    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head=newNode;
            tail=newNode;
            newNode.next=head;  //tail.next=head;
            return;
        }
        tail.next=newNode;
        tail=newNode;
        tail.next=head;   //newNode.next=head ??
    }
    
    public void display(){
        if(head == null){
            return;
        }
        Node tempNode = head;
       do{
            System.out.print(tempNode.data+" ");
            tempNode=tempNode.next;
        }
        while(tempNode !=head);
    }
    
    //deletion from last
    public void deleteLast(){
        
        if(head == null){
            System.out.println("list is empty");
            return;
        }
        if(head == tail ){
            System.out.println("list has one element");
            head =null;
            tail=null;
            return;
        }
        Node temp=head;
         while(temp.next != tail){
           temp=temp.next;
         }
            temp.next=head;
              tail=temp;
    }
    
    public void removeFirst(){
         head = head.next;
         tail.next=head;
    }
}