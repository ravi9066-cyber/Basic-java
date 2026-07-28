public class vowel2 {

    //Write a Java program to check if a vowel is present in a string using regular expression.
//input.toLowerCase().matches(".[aeiou].");

    public static void main(String[] args) {      
         String test = "ravi ratan raj";
         
        if(test.toLowerCase().matches(".*[aeiou].*"))
        {
            System.out.println("Vowels are present in a given String");
        }
        else
        {
            System.out.println("Vowels are not present in a given String");
        }
    }   
}