package firstSemester.chapter3;
import java.util.Scanner;
public class Chapter34 {
        public static void main(String[] args)
        {
            int mark;
            Scanner scanner = new Scanner(System.in);
            System.out.println("What exam mark did you get? ");
            mark = scanner.nextInt();
            if (mark >= 40)
            {
                if(mark >= 70) {
                    System.out.println("Congratulations, you passed with a distinction");
                }
                else {
                    System.out.println("Congratulations, you passed");
                }
            }
            else
            {
                System.out.println("I'm sorry, but you failed");
            }
            System.out.println("Good luck with your other exams");
        }
    }

