public class largestNumber {
    public static int largest(int num [] , int largest) {
        for(int i = 0; i< num.length; i++) {
            if(largest < num[i]) {
                largest = num[i];
            }
        }
        return largest;

    }

    public static int smallest(int num [] , int smallest) {
        for(int i = 0; i<num.length; i++) {
            if(smallest > num[i]) {
                smallest = num[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int num [] = {3,5,8,1,2};
        int largest  = Integer.MIN_VALUE; // -infinity
        int smallest = Integer.MAX_VALUE; // + infinity

        System.out.println("Largest value is : " + largest(num, largest) );
        System.out.println("smallest value is : " + smallest(num, smallest) );



    }
}