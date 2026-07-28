public class equal {

    public static void main(String[] args) {   //Find all pairs of elements whose sum is equal to given number
         int[] test =  {45,67,3,1,34,567,3,5656,45,29,6,787,756,33,2};
         int number = 35;
         
         for(int i=0; i<test.length-1; i++)
         {
             int add = test[i]+test[i+1];
             if(add==number)
             {
                System.out.println("Pair whose sum is equal to 35 is :" + test[i] + " , " + test[i+1]);
             }
         }
    }
    
}
