package firstSemester.chapter5;
import java.util.Scanner;
public class Chapter53 {



    public static void main (String [] args){


        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome , this program calculate the area and perimeter of a rectangle");

        System.out.print("Enter the length of the rectangle : ");
        double length = scanner.nextDouble();
        System.out.print("Enter the width of the rectangle : ");
        double width = scanner.nextDouble();

        System.out.println("The area is " + area(length,width) );
        System.out.println("The perimeter  is " + perimeter(length, width) );

        scanner.close();
    }
    static double area (double length,double width){
        return length * width;
    }

    static double perimeter (double length,double width){
        return 2 * (length + width);
    }
}