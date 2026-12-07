public class Pairs {
    public static void pairInArray(int nums []) {
        int total_pairs = 0;
        for(int i = 0; i<nums.length; i++) {
            for(int j = i+1; j<nums.length; j++){
                System.out.print("("+ nums[i] + ","+nums[j] +")");
                total_pairs +=1;
            }
            System.out.println();
        }
        System.out.println("Total pairs = " + total_pairs);
    }
    public static void main(String[] args) {
        int nums [] = {2,4,6,8,10};

        pairInArray(nums);
    }
}