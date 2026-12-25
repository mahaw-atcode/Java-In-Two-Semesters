package firstSemester.chapter3;

import java.util.Scanner;

public class Chapter36 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Welcome to our Computer Shop.The basic system costs $375.99.");

        System.out.println(" Which Screen do you prefer? (Enter 1 or 2)");
        System.out.println(
                "1: 38 cm wide screen ( price - $75.99). 2: 44 cm wide screen (price - $99.99");
        int choiceScreen = scanner.nextInt();
        scanner.nextLine();
        System.out.println("would you like to have an anti-virus software(price -65.99). Enter yer/no");

        String Choice = scanner.nextLine();
        System.out.println("would you like to have a printer (price -$125.00). Enter yer/no");

        String choice = scanner.nextLine();


        scanner.close();

    }
}