package firstSemester.chapter6;

import java.util.Scanner;

public class Chapter64 {
    public static void main(String[] args) {

        int[]javaStudents;


        int[] examMarks = enterExamMarks(40);
        increaseMarks(examMarks);
        System.out.println(allHavePassed(examMarks));

    }


    static int [] enterExamMarks(  int numberOfStudents){
      Scanner scanner = new Scanner(System.in);
        int[] emptyArray = new int[numberOfStudents];

        for(int i = 0 ; i < numberOfStudents; i++ ){
            System.out.println("Enter the mark of student " + i+1);
             emptyArray[i] = scanner.nextInt();
            scanner.nextLine();
       }
        return emptyArray;
    }

    static void increaseMarks(int[] examMarks){
      for(int i=0; i < examMarks.length; i++){
          examMarks[i] += 5;
      }
//        return examMarks;
    }
// static boolean  allHavePassed(int[] examMarks){
//        boolean passingState = false;
//    for(int mark : examMarks){
//       if(mark >= 40){
//           passingState =  true;
//       }
//       else {
//           passingState =  false;
//       }
//    }
//    return passingState;

// }
    //warning !!! ai code
    static boolean allHavePassed(int[] examMarks) {
        for (int mark : examMarks) {
            if (mark < 40) {
                return false; // The moment one person fails, the whole condition is false
            }
        }
        return true; // If the loop finishes without returning false, everyone passed
    }

}
