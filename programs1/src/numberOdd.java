import java.util.HashMap;
import java.util.Map;

public class numberOdd {
    
public static void main(String[] args) {
        int[] test =  {45,67,3,756,34,567,3,5656,45,34,6,787,756,34};
        
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        
        for(int i:test){
            if(map.containsKey(i))
            {
                map.put(i, map.get(i)+1);
            }
            else
            {
                map.put(i,1);
            }
        }
        
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue()%2==1)
            {
                System.out.println("Key is :- " + entry.getKey() + " " +"Value is :- " + entry.getValue());
            }
        }
    }
}