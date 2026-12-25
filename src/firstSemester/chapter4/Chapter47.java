package firstSemester.chapter4;
import java.util.Scanner;
public class Chapter47 {
    public static void main(String[] args) {

        int num; // to hold user response
        char response;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.print("Size of square?: ");
            num = scanner.nextInt();
            scanner.nextLine();
            if (num >= 2 && num <= 20) {

                for (int i = 1; i <= num; i++)  // number of rows fixed to 'num'
                {
                    for (int j = 1; j <= num; j++) // number of stars in a row fixed to 'num'
                    {
                        System.out.print("*");
                    }
                    System.out.println();
                }
            }
              else {
                 System.out.println("Enter a number between 2 and 20");    }


      System.out.print("Do you want to continue?: ");
      response = scanner.next().charAt(0);

     }while (response == 'y' || response == 'Y' );


        scanner.close();
    }
}