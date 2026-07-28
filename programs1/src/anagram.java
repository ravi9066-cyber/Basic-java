import java.util.Arrays;

public class anagram {

      public static void main(String[] args) {
        
        String s1 = "Race";
        String s2 = "Care";
        
        char[] s11 = s1.toLowerCase().toCharArray();
        char[] s12 = s2.toLowerCase().toCharArray();
        
        Arrays.sort(s11);
        Arrays.sort(s12);
        if(s11.length == s12.length)
        {
           if(Arrays.equals(s11, s12))
           {
               System.out.println("Strings are anagram");
           }
           else
             {
            System.out.println("Strings are not anagram");
            }
       }
        else
        {
            System.out.println("Strings are not anagram");
        }
    }
    
}
