public class subArraySum2  {
    public static void Maxsubarraysum(int numbers []) {
        int currSum = 0; 
        int prefix[] = new int [numbers.length];
        int max = Integer.MIN_VALUE;

        // calculate prefix array
        prefix[0] = numbers[0];
        for(int i = 1; i<numbers.length; i++) {
            prefix[i] = prefix[i-1] + numbers[i];
        }

        for(int i = 0; i<numbers.length; i++) {
            for(int j = i; j<numbers.length; j++){


                // prefix sum calculate
                currSum = i == 0 ? prefix[i] : prefix[j] - prefix[i-1];
                if(max < currSum) {
                    max = currSum;
                }
                
            }
        }

        System.out.print("max subarray sum =  " + max);

    }
    public static void main(String[] args) {
        int numbers [] = {1, -2, 6, -1, 3};
        Maxsubarraysum(numbers);
    }
}