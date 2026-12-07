public class hw_linear {
    public static int linear(String arr [], String key )  {
        for(int i = 0; i<arr.length; i++) {
            if(arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String menu [] = {"dosa " , "samosa" , "piza" , "idli"};
        String key = "idli";

        int index = linear(menu , key);

            if(index == -1) {
                System.out.println("Not found");
            }else {
                System.out.println("Found at index : " +index);
            }
    }
}