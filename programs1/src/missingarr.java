public class missingarr {

    public static void main(String[] args) {
        int[] test =  {1,2,3,4,5,6,8,9};                  //find missing number of an array of first n ntural numbers
        int originalSize = test.length + 1;
        int orgSum = 0;
        
        int sum1 = (originalSize*(originalSize+1))/ 2;
        for(int i : test)
        {
            orgSum = orgSum+i;
        }
        System.out.println(sum1-orgSum);
    }
    
}
