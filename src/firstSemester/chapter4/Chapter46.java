package firstSemester.chapter4;
import java.util.Scanner;
public class Chapter46 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //code for part a
//        for (int i = 1; i <= 12; i++){
//            System.out.println(i + "x 6  = " + i*6);
//        }


        // code for part b

//        System.out.println("Which number's time table would you like to see?:");
//        int num = scanner.nextInt();
//        for (int i = 1; i <= 12; i++){
//            System.out.println(i + "x" + num + "= " + i* num);
//        }


//   while(num < 2){
//            System.out.println("Incorrect !Enter a valid number ");
//            num = scanner.nextInt();
//        }

//        for (int i = 1; i <= 12; i++){
//            System.out.println(i + "x" + num + "= " + i* num);
//        }


        // CODE FOR PART D


        char choice;
        do {
            System.out.print("Which number's time table would you like to see?: ");
            int num = scanner.nextInt();
            scanner.nextLine();

            while (num < 2) {
                System.out.print("Incorrect !Enter a valid number ");
                num = scanner.nextInt();
                scanner.nextLine();
            }

            for (int i = 1; i <= 12; i++) {
                System.out.println(i + "x" + num + "= " + i * num);
            }

            System.out.print("would you like to continue? (Enter y/n) ");
            choice = scanner.next().charAt(0);
            scanner.nextLine();
            System.out.println();


        }while(choice == 'y' || choice == 'Y');

    }
}
