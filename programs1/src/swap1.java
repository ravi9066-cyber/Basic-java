public class swap1 {

    public static void main(String[] args) {   // Swap 2 numbers without using third variable.
         int a = 21;
         int b = 23;
         
         a = a+b;
         b = a-b;
         a = a-b;
         
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
    }
    
}
