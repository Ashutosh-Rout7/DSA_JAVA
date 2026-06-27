package stack;

public class Main1_LL {
    public static void main(String[] args) {
        Stack1_LL sl1 = new Stack1_LL();
          sl1.push(10);
          sl1.push(20);
          sl1.push(30);
           
           sl1.travarse();
           
           System.out.println("");
           System.out.println("POP is : "+sl1.pop());
           sl1.travarse();
    }
            
}
