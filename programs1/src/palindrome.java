public class palindrome {
      //Program: To check if a string is palindrome string
    public static void main(String[] args) {
        
        String s = "malayalam";
        
        StringBuffer buffer = new StringBuffer(s);
        String reversedString = buffer.reverse().toString();
         
        if(s.equals(reversedString))
        {
            System.out.println("String is a palindrome string");
        }
        else
        {
            System.out.println("String is not a palindrome string");
        }
    }
}