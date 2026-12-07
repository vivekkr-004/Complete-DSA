import java.util.*;
public class main {
    public static void main(String[] args) {

        // creating an arrays
        // int num [] = {1,2,3,4};
        // String fruits [] = {"apple", "orange", "mango"};
        
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[100];

        // input arrays
        marks[0] = sc.nextInt();
        marks[1]= sc.nextInt();
        marks[2] = sc.nextInt();

        // print marks arrays:
        System.out.println("Marks of phy : " + marks[0]);
        System.out.println("Marks of che : " + marks[1]);
        System.out.println("Marks of maths : " + marks[2]);

        // update marks of maths
        marks[2] = 100;
        System.out.println("Updated marks of maths : " + marks[2]);


        int percentage = (marks[0] + marks[1] + marks[2]) / 3;
        System.out.println("percentage of 3 sub : " + percentage + "%");

        // calculate length of marks arrays
        System.out.println("Length of array is : " + marks.length);




    }
}