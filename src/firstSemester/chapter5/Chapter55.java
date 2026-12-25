package firstSemester.chapter5;

import java.util.Scanner;

public class Chapter55 {
    public static void main (String [] args) {
        // F = 9/5 * Tc + 32
        // c= 5/9(F-32)
        Scanner scanner = new Scanner(System.in);
        int userChoice;
        System.out.println("Wellcome to the temperature conversion program");
       do{
//           boolean status = false;
           String menu = """
                Enter a choice (1-3)
                1.convert Fahrenheit to Celsius
                2.convert Celsius to Fahrenheit
                3. quit
                """;
           System.out.println(menu);
           userChoice = scanner.nextInt();
           scanner.nextLine();


//           if(userChoice == 1 || userChoice == 2 || userChoice == 3){
//               status = true;
//           }
//           while(!(status)){
//               System.out.println("Incorrect! please enter 1 - 3 only");
//           }


           switch (userChoice){
               case 1:

                   System.out.print("Enter the temperature in Fahrenheit: ");
                   double fahrenheit = scanner.nextDouble();
                   scanner.nextLine();
                   while(fahrenheit < -459.67 ){
                       System.out.println("Temperature can't be below -459.67");
                       System.out.print("Enter the temperature in Fahrenheit: ");
                       fahrenheit = scanner.nextDouble();
                       scanner.nextLine();
                   }
                   System.out.println("The temperature in °C is " + toCelsius(fahrenheit));
                   break;
               case 2:
                   System.out.print("Enter the temperature in Celsius: ");
                   double celsius = scanner.nextDouble();
                   scanner.nextLine();

                   while(celsius < -273.15){
                     System.out.println("Temperature can't be below -273.15");
                           System.out.print("Enter the temperature in Celsius: ");
                            celsius = scanner.nextDouble();
                           scanner.nextLine();
                   }
                   System.out.println("The temperature in °F is " +  toFahrenheit(celsius));
               break;
               case 3:
                   System.out.println("Thanks for using our program");
               break;
               default:
                   System.out.println("Incorrect! please enter 1 - 3 only");
           }
           System.out.println();

       } while (userChoice != 3);


        scanner.close();
    }
    static double toCelsius( double tempFahrenheit){
       return 5.0/9.0 * (tempFahrenheit - 32);
     }
    static double toFahrenheit( double tempCelsius){
        return  (9.0/5.0 * tempCelsius) + 32;
    }
}
