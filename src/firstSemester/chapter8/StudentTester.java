package firstSemester.chapter8;

import firstSemester.chapter7.EasyScanner;

import java.util.ArrayList;

public class StudentTester {
    public static void main (String [] args){

        ArrayList <Student> students = new ArrayList <> ();

students.add(new Student("John", "5"));
students.add(new Student("James", "6"));
students.add(new Student("Johnson", "7"));

        for (Student student : students) {
            System.out.println(student.getNumber());
        }
        for (Student student : students) {
            System.out.println(student.getName());
        }
        for (Student student : students) {
            System.out.println("Enter  marks for English");
            int englishMark = EasyScanner.nextInt();
            System.out.println("Enter  marks for Maths");
            int mathsMark = EasyScanner.nextInt();
            System.out.println("Enter marks for Science");
            int scienceMark = EasyScanner.nextInt();

         student.enterMarks(englishMark, mathsMark,scienceMark);
        }
        for (Student student : students) {
            System.out.println(student.getMathsMark());
            System.out.println(student.getEnglishMark());
            System.out.println(student.getScienceMark());
            System.out.println(student.calculateAverageMark());

            System.out.println("Enter the fee");
            double fee = EasyScanner.nextDouble();
            Student.setFee(fee);
            System.out.println(Student.getFee());
        }


    }
}
