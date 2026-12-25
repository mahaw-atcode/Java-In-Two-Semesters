package firstSemester.chapter4;

import java.util.Scanner;

public class Chapter42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("*** Even numbers starting from 1 ***");
        System.out.println();
        System.out.println("Enter the last number: ");
        int num = scanner.nextInt();
//        for (int i = 1; i <= 20; i++)
        for (int i = 1; i <= num; i++)
        {

            if (i % 2 == 0) // check if number is even
            {
                System.out.println(i); // number displayed only when it is checked to be even
            }
        }

       // code for part c
        for (int i = 1; i <= num; i++)
        {

            if (i % 2 == 0) // check if number is even
            {
                System.out.println(i + " is even");
            }
            else {
                System.out.println(i + " is odd ");
            }
        }

















    }
}
