package stack;

public class Example1 {
    
       void m1()
        {
            m2();
         }
        
        void m2()
        {
         m3();
        }
        
        void m3()
        {
         System.out.println("Hello");
        }
    public static void main(String[] args) {
        Example1 ex1 = new Example1();
        ex1.m1();
      
    }
}
