public class adding {       //Find pair whose sum is closest to zero in array in java

    public static void main(String[] args) {
         int[] test =  {45,67,3,756,34,567,3,5656,45,34,6,787,756,34};
         int a = test[0];
         int b = test[1];
         int sum = a+b;
         
         for(int i=0; i<test.length-1; i++)
         {
             int add = test[i]+test[i+1];
             if(add<sum)
             {
                 sum = add;
                 a = test[i];
                 b = test[i+1];
             }
         }
         
         System.out.println("Pair of number is :" + a + " , " + b + " and addition is :- " + sum);
    }
}