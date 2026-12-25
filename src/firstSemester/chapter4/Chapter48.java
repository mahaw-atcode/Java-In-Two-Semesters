package firstSemester.chapter4;
import java.util.Scanner;

public class Chapter48 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double PI = 3.1416;
        int response;
        double radius;
        String menu = """
                [1] Set radius
                [2] Display radius
                [3] Display area
                [4] Display perimeter
                [5] Quit
                """;

        System.out.println("Welcome! This program calculates the area and perimeter of a circle .");




radius = 0;




       do {
           System.out.println(menu);
           System.out.print("Enter a choice (enter 1 -5): ");
           response = scanner.nextInt();
           scanner.nextLine();

            switch (response) {
                case 1:
                    System.out.print("Enter the radius: ");
                    radius = scanner.nextDouble();
                    scanner.nextLine();
                    while (radius < 0) {
                        System.out.println("radius cannot be negative");
                        System.out.print("Enter the radius: ");
                        radius = scanner.nextDouble();
                        scanner.nextLine();
                    }
                    break;
                case 2:
                    System.out.println("The radius is " + radius);
                    break;
                case 3:    double area = PI * (radius * radius);
                    System.out.println("The area of the circle is " + area);
                    break;
                case 4:   double perimeter = 2 * PI * radius;
                    System.out.println( "The perimeter of the circle is " + perimeter);
                    break;
                case 5:
                    System.out.println("Thanks for using our program");
                    break;

                default:
                    System.out.println("Invalid ! Please enter a valid number\n ");

            }


       } while(response != 5);


    }
}
