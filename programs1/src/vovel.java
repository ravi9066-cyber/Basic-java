public class vovel {

    public static void main(String[] args) {     //Write a Java program to check if a vowel is present in a string
         String test = "siddhant";
         int temp = 0;
         
        for(int i=0; i<test.length(); i++)
        {
            char c = test.charAt(i);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
            {
                System.out.println("Vowel present at value is :- " + c);
                temp++;
            }
        }
        
        if(temp==0)
        {
            System.out.println("Vowel not present in given String");
        }
    }   
}