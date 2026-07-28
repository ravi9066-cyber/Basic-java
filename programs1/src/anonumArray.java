public class anonumArray {
    static void m1(int[] arr) {
        for (int i : arr) {
            System.out.println(i);
        }
    }
    
    
    public static void main(String[] args) throws Exception {
        m1(new int[]{10, 20, 30, 40});  // Anonymous array
    }
}
