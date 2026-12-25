package firstSemester.chapter4;
import java.util.Scanner;
public class Chapter49 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String menu = """
                [1] Get gum
                [2] Get chocolate
                [3] Get popcorn
                [4] Get juice
                [5] Display total sold so far
                [6] Quit """;

        int response;
        double price;
        int quantity1 = 0;
        int quantity2 = 0;
        int quantity3 = 0;
        int quantity4 = 0;


        do  {
            System.out.println("Welcome to this program: ");
            System.out.println(menu);
            response = scanner.nextInt();
            scanner.nextLine();


            switch (response){
                case 1:
                    System.out.println("How many gums would you like to have? ");
                    quantity1 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("You have bought " + quantity1 + " gums.");
                    break;
                case 2:
                    System.out.println("How many chocolates would you like to have? ");
                    quantity2 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Here is your  chocolates");
                    break;
                case 3:
                    System.out.println("How much g of popcorn would you like to have? ");
                     quantity3 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Here is your chocolates");
                    break;
                case 4:
                    System.out.println("How many ml of juice do you need? ");
                    quantity4 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Here is your juice");
                    break;

                case 5:
                    System.out.println("Enter item code (1 -4)");

                    System.out.println("""
                                    1 for gums
                                    2 for chocolates
                                    3 for popcorn
                                    4 for juice
                                    """);
                    int itemCode = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println();

                    switch (itemCode) {
                        case 1:
                            System.out.println("you have bought " + quantity1 + " gums");
                            break;
                        case 2:
                            System.out.println("you have bought " + quantity2 + " chocolate bars");
                            break;
                        case 3:
                            System.out.println("you have bought " + quantity3 + " grams of popcorn");
                            break;
                        case 4:
                            System.out.println("you have bought " + quantity4 + " juice");
                            break;
                        default:
                            System.out.println("Please enter 1 - 4 only");
                    }
                    break;
            }

        }while (response != 6);


    scanner.close();
    }
}
