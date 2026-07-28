public class Fibbonici1 {    // Fibbonici series Using recursion

    static int fibonacci(int n) {
        if (n <= 1) {
            return n;  // Base case: fib(0)=0, fib(1)=1
        }
        return fibonacci(n - 1) + fibonacci(n - 2);  // Recursive relation
    }

    public static void main(String[] args) {
        int terms = 10;  // Number of terms in the series

        System.out.println("Fibonacci Series up to " + terms + " terms:");
        for (int i = 0; i < terms; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}