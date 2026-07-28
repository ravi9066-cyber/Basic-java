import java.util.Arrays;

public class oddEven {

    public static void main(String[] args) {
        int[] test =  {0,1,0,2,1,1,2,2,2,2,1,1,2,2,0,0,0,2,1,0,0};    //Separate odd even numbers in java
        
        Arrays.sort(test);
        for(int i : test)
        {
            System.out.print(i + " ");
        }
    }
}