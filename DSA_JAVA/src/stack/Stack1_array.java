package stack;

public class Stack1_array {

    int arr[];
    int top;
    int capacity;
    
    public Stack1_array(int size) {
        arr= new int[size];
        top=-1;  //not pointing OR no element in stack
        capacity=size;
    }
    
    //add elements
    public void push(int data){
        if(top == capacity-1){
            System.out.println("Stack is full");
        }
        top++;
        arr[top]=data;
    }
    
    //traverse stack
   public void traverse(){
       System.out.println("stack elements are:- ");
        for(int i=top;i>=0;i--){
         System.out.print(arr[i]+" ");
       }
   }
   
   public int pop(){
       int value = arr[top];
       top--;
       return value;
   }
   public int peak(){
       int value = arr[top];
       return value;
   }
}
