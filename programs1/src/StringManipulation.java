public class StringManipulation {
    public static void main(String[] args) {
        String original = "my name is ravi ratan raj";     //Reverse the String word statement from last to first and print "raj ratan ravi is name my"
        String[] test = original.split(" ");
        String result = "";
        for(int i=test.length-1; i>=0; i--)
        {
            result = result + test[i] + " ";
        }
        System.out.println(result.trim());
    }
}