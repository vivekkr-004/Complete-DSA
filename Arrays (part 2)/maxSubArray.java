public class maxSubArray {
    public static void subArray(int arr []) {
        
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        
        // nested loop
        for(int i = 0; i<arr.length; i++) {
            for(int j = i; j<arr.length; j++) {
                sum = 0;
                for(int k = i; k<=j; k++) {
                    System.out.print(arr[k]+" ");
                    sum += arr[k];
                }
                System.out.println(sum);
                if(min > sum ) {
                    min = sum;
                }
                if (max < sum) {
                    max = sum;
                }
                System.out.println();
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
    public static void main(String[] args) {
        int arr [] = {2,4,6,8,10};
        subArray(arr);
        
    }
}