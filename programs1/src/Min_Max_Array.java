import java.util.Arrays;

public class Min_Max_Array {

    public static void main(String[] args) {
        int[] test = {45,67,3,756,34,567,3,5656,45,6,787,756,34};     // "Find Maximum and Minimum Element in an Array" program
       Arrays.sort(test);
        
        System.out.println("Smallest Number :- " + test[0]);
        System.out.println("Largest Number :- " + test[test.length-1]);
     }
}