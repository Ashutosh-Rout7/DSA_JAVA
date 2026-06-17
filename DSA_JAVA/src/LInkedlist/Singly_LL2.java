package LInkedlist;

public class Singly_LL2 
{
    class Node
    {
        int data;
        Node next;
        
        Node(int data){
            this.data=data;
            next=null;
        }
    }
     Node head;
     Node tail;
        
        public void addFirst(int data){
            Node newNode = new Node(data);
            
            if(head == null){
                head=newNode;
                tail=newNode;
                tail.next=null;
                return;
            }
            newNode.next=head;
            head=newNode;
        }
        
        public void show(){
            Node tempNode = head;
            while(tempNode != null){
                System.out.println(tempNode.data);
                 tempNode=tempNode.next;
            }
           
        }
}
