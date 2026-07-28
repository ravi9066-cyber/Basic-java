class Stringmanipulation1 {
    public static void main(String[] args) {
        String original = "my name is ravi ratan raj";
        String[] updated = original.split("");
        String result = "";
        for(int i=updated.length-1; i>=0; i--){
            
           result = result + updated[i] + "";
            
    }
    System.out.println(result.trim());
}
}