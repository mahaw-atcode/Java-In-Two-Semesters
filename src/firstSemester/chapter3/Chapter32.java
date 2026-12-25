package firstSemester.chapter3;
import java.util.Scanner;
public class Chapter32 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        System.out.print("What is the sum of the two numbers?: ");
        int guess = scanner.nextInt();


        if(guess == (num1 + num2)){
            System.out.println("Your guess is correct! ");
        }

        else{
            System.out.println("Incorrect answer ! Their sum is: " + (num1 + num2));
        }

















    }
}
