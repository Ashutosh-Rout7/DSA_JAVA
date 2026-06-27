package queue;

public class Queue_CircularArray {
    
    int arr[];
    int front;
    int rear;
    int size;
    Queue_CircularArray(int size){
        arr = new int[size];
        front=-1;
        rear=-1;
        this.size=size;
    }
    public void Enqueue(int data){
        if(front == -1){
            front=0;
        }
        rear = (rear+1)%size;
        arr[rear]=data;
    }
    
    public void display(){
        
        if(front == -1){
            System.out.println("Queue is empty");
            return;
        }
        int i=front;
        while(true){
            System.out.print(arr[i]+" ");
            if(i == rear){
                break;
            }
            i=(i+1)%size;   
        }
    }
    
    public void Dequeue(){
         if(front == -1){
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Remove element is:- "+arr[front]);
        front=(front+1)%size;
    }
}
