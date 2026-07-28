import java.util.ArrayList;
import java.util.Arrays;

public class shortenARay {

    public static void main(String[] args) {
        int[] test =  {0,1,0,0,0,1,0,1,1,0,0,0,0,1,1,0,0,0,0,1,1,1,0,1,1,0};    //Sorting a binary array.
        Arrays.sort(test);
        //char[] ch = {'b','b','f','b','f'};
        ArrayList<Integer> list_0 = new ArrayList<Integer>();
        ArrayList<Integer> list_1 = new ArrayList<Integer>();
        
        for(int i:test)
        {
            if(i==0)
            {
                list_0.add(i);
            }
            else
            {
                list_1.add(i);
            }
        }
        
        System.out.println(list_0 + " "); 
        System.out.println(list_1 + " ");
    }
    
}
