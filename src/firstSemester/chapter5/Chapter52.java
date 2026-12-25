package firstSemester.chapter5;

import java.util.Scanner;

public class Chapter52 {
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome! This program converts weight from pounds to kilos\n");
        System.out.print("Enter your weight in pounds: ");
        double weightPound = scanner.nextDouble();

       double weightKilo = conversion(weightPound);
        System.out.println( "Your weight is " + weightKilo + " kg");






        scanner.close();
    }
    static double conversion(double weight){
double weightInKilo = weight / 2.2;
return weightInKilo;
    }

}
