public class arrayReference {

    public static void Update(int arr [], int nonChange) {
        // a copy of reference is passed to a method & both reference point to the same array object.
        for(int i = 0; i<arr.length; i++) {
            arr[i] = arr[i] + 1;
        }

        nonChange = 10;
    }
    public static void main(String[] args) {
        int marks [] = {97,98,99};
        int nonChange = 5;

        Update(marks , nonChange);
        System.out.println(nonChange); // 5
        

        for(int i = 0; i<marks.length; i++) {
            System.out.println(marks[i]+ " ");
        }
        System.out.println();
    }



}