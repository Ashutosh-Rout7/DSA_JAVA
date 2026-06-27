package queue;

public class Queue_CircularArrayMain {
    public static void main(String[] args) {
        Queue_CircularArray qca = new Queue_CircularArray(5);
        qca.Enqueue(10);
        qca.Enqueue(20);
        qca.Enqueue(30);
        qca.Enqueue(40);
        qca.Enqueue(50);
        //qca.Enqueue(10);
        
        qca.display();
        System.out.println("");
        qca.Dequeue();
        qca.display();
    }
}
