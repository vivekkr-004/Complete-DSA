import java.util.*;
public class reverse {
    public static void reverseArray(int num []) {
        int start = 0, end = num.length-1; 

        // swap
        while (start < end) {
            int temp = num[end];
            num[end] = num[start];
            num[start] = temp;

            start ++;
            end --;

        }
    }
    public static void main (String args[]) {
        int num [] = {2,4,6,8,10};
        
        reverseArray(num);


        for(int i = 0; i<num.length; i++) {
            System.out.print(num[i]+ " ");
        }
        System.out.println();

        // convert array to string 
        // System.out.print(Arrays.toString(num));  // [10, 8, 6, 4, 2]
    }
}