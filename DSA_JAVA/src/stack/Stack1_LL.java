package stack;

public class Stack1_LL {
    
    class Node{
        
        int data;
        Node next;
        
        Node(int data){
            this.data=data;
            next=null;
        }
    }
    
    Node top;
    
    //push data dynamically
    public void push(int data){
        if(top == null){
            System.out.println("stack is empty");
        }
        Node newNode = new Node(data);
        newNode.next=top;   
        top=newNode;            //top points to newNode
    }
    
    //traverse stack
    public void travarse(){
        Node temp=top;   
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    
    //pop element
    public int pop(){
        if(top == null){
            System.out.println("stack is empty");
        }
        int value=top.data;
        top=top.next;
        return value;
    }
}
