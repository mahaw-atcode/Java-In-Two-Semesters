package firstSemester.chapter3;

import java.util.Scanner;

public class Chapter35 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your weight: ");
        double weight = scanner.nextDouble();
        System.out.print("Enter your height: ");
        double height = scanner.nextDouble();

        double BMI = weight / (height * height);
        System.out.println("Your BMI is " + BMI);

        if (BMI < 18.5 ){
            System.out.println("You are underweight");
        }
        else if (BMI > 18.5 && BMI < 24.5 ){
            System.out.println("Your weight is healthy");
        }
        else {
            System.out.println("You are over weight!");
        }

        scanner.close();

    }
}
