package firstSemester.chapter3;

import java.util.Scanner;
public class Chapter31 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();


        if (num1 == num2) {
            System.out.println("NUMBERS ARE EQUAL");
        }
        else if(num1 > num2) {
            System.out.println("NUMBERS ARE NOT  EQUAL");
            System.out.println("FIRST NUMBER BIGGER");

        }

        else  {
            System.out.println("NUMBERS ARE NOT  EQUAL");
            System.out.println("SECOND NUMBER BIGGER");
        }

    }
}
