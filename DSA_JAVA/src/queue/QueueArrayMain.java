package queue;

public class QueueArrayMain {
    public static void main(String[] args) {
        QueueArray qa = new QueueArray(5);
        
        qa.Enqueue(10);
         qa.Enqueue(20);
          qa.Enqueue(30);
           qa.Enqueue(40);
            qa.Enqueue(50);
            
            qa.show();
            
            System.out.println("");
            qa.Dequeue();
            qa.show();
    }
}
