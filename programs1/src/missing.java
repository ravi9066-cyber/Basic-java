import java.util.Arrays;

public class missing{

    public static void main(String[] args) {
        int[] test =  {45,67,3,756,34,567,3,5656,45,6,787,756,34};    //Find the missing number in an array program
        int[] outputArray = {45,67,3,756,34,567,3,45,6,787,756,34};
         //3,3,6,34,34,45,45,67,567,756,756,787,.......
         //3,3,6,34,34,45,67,567,756,756,787,..........
        Arrays.sort(test);
        Arrays.sort(outputArray);
        
        for(int i = 0; i<test.length; i++)
        {
            if(i==test.length-1)
            {
                System.out.println("Missing value is :- " + test[i]);
            }
            else if(test[i] != outputArray[i])
            {
                System.out.println("Missing value is :- " + test[i]);
                break;
            }
        }
    }
}
