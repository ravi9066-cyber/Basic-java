public class closed1 {

    public static void main(String[] args) {    //Find pair whose sum is closest to X in array in java
         int[] test =  {45,67,3,2,34,567,3,5656,45,34,6,787,756,33,1};
         int a = test[0];
         int b = test[1];
         int difference = (a+b) - 35;
         int number = 35;
         
         for(int i=1; i<test.length-1; i++)
         {
             int add = test[i]+test[i+1];
             int dif1 = Math.abs(add-number);
             if(dif1<difference)
             {
                 difference = dif1;
                 a = test[i];
                 b = test[i+1];
             }
         }
         
         System.out.println("Closest pair to 35 is :" + a + " , " + b);
    }
    
}
