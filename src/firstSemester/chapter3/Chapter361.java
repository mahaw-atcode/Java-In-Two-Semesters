package firstSemester.chapter3;

import java.util.Scanner;

public class Chapter361 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to our Computer Shop");

        System.out.println(" Which Screen do you prefer? (Enter 1 or 2)");
        System.out.println(
                "1: 38 cm wide screen.  2: 44 cm wide screen ");
        int choiceScreen = scanner.nextInt();
        scanner.nextLine();
        System.out.println("would you like to have an anti-virus software? Enter yer/no");
        String choice = scanner.nextLine();
        System.out.println("would you like to have a printer? Enter yer/no");
        String choice2 = scanner.nextLine();
        double totalSum = 375.99;
        if(choiceScreen == 1){
            totalSum += 75.99;
        }
        else{
            totalSum += 99.99;
        }
        if(choice.equals("yes") ){
            totalSum += 65.99;
            if(choice2.equals("yes") ){
                totalSum += 125.00;
            }
        }
        System.out.println("Your total is " + totalSum);

        scanner.close();

    }
}