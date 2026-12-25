package firstSemester.chapter5;
// A java program to convert a  sum of money to different currencies
import java.util.Scanner;

public class Chapter54 {
   static Scanner scanner = new Scanner(System.in);

    public static void main (String [] args) {

        char userChoice;
        do {
            System.out.println("Welcome to currency conversion");
            double sum = getSum();
            double rate = getRate();
            double finalAmount = sum * rate;
            display(finalAmount);
            System.out.print("Do you want to continue? (Enter yes/no): ");
            userChoice = scanner.next().charAt(0);
        } while (!(userChoice == 'n' || userChoice == 'N'));

    }

    static double getSum(){
        System.out.print("Enter sum of money: ");
        return scanner.nextDouble();
    }
    static double getRate(){
        System.out.print("Enter the rate exchange: ");
        return scanner.nextDouble();
    }
    static double convert(double sum, double rate){
        return (sum * rate);
    }
    static void display( double result){
        System.out.println("The converted sum is " + result);
    }

}
