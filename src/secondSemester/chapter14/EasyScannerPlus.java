// warinig ai code (partially ai modified)
package secondSemester.chapter14;

import java.util.Scanner;

public class EasyScannerPlus {

    static int nextInt() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter number: ");
                String num = scanner.nextLine();
                return Integer.parseInt(num); // If valid, returns immediately and exits loop!
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input");
                // Loop automatically repeats here
            }
        }
    }

    static double nextDouble() {
        Scanner scanner1 = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter number: ");
                String num1 = scanner1.nextLine();
                return Double.parseDouble(num1); // If valid, returns immediately and exits loop!
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input");
                // Loop automatically repeats here
            }
        }
    }
}