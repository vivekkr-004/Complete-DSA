public class binarySearch {
    public static int binary(int nums [] , int key) {
        int start = 0;
        int end = nums.length-1;

     
        while (start <= end) {
            int mid = (start + end )/ 2;
            
            if(nums[mid] > key) {
                end = mid - 1;
            }
            else if(nums[mid] < key) {
                start = mid+1;
            }else {
                return mid;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums [] = {2,4,6,8,10,12,14,16};
        int key = 12;

        int index  = binary(nums, key);
        if(index  == -1) {
            System.out.println("Not found");
        }else {
            System.out.println("Found at index " +index);
        }

    }
}