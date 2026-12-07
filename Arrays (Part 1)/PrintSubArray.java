public class PrintSubArray {
    public static void Subarray(int num []) {

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum = 0;

        // nested loop
        for(int i = 0; i<num.length; i++){
            for(int j = i; j<num.length; j++) {
                sum += num[j];
                for(int k = i; k<=j; k++ ) {
                    System.out.print(num[k] + " ");
                }
                System.out.print("SubArray sum = "+sum);
                if(min > sum) {
                    min = sum;
                }
                if(max < sum) {
                    max = sum;
                }
                System.out.println();
            }
            sum = 0;
            System.out.println();
        }
        System.out.println("Subarray sum min value : " +min);
        System.out.println("Subarray sum max value : " +max);
    }
   public static void main (String args []) {
    int num [] = {2,4,6,8,10};
    Subarray(num);

   }
}