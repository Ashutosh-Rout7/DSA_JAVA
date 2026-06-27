package queue;

public class QueueArray {
    
    int arr[];
    int front;
    int rear;
    QueueArray(int size){
       arr =  new int[size];
       front = -1;     //empty case
       rear = -1;       //empty case
    }
    
    public void Enqueue(int data){
        
        if(rear == arr.length-1){
            System.out.println("Queue is full");
            return;
        }
        //add element
        if(front == -1){
            front = 0;
        }
        rear++;
        arr[rear]=data;
    }
    
          public void Dequeue(){
              
               if(front == -1){
             System.out.println("Queue is empty");
             return;
         }
             //remove from front
              System.out.println("Remove Element is:- "+arr[front]);
             front++;
        }
    
     public void show(){
         
         if(front == -1){
             System.out.println("Queue is empty");
             return;
         }
        for(int i=front;i<=rear;i++){
            System.out.print(arr[i]+" ");
        }
    }
     

}
