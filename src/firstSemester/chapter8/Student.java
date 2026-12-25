package firstSemester.chapter8;

public class Student {
    private String studentNumber;
    private String studentName;
    private int markForMaths = -1;
    private int markForEnglish = -1;
    private int markForScience = -1;
    private static double fee = 3000;

    // The methods
    public Student(String studentName, String studentNumber){
        this.studentName = studentName;
        this.studentNumber= studentNumber;
    }

    public  String  getNumber(){
        return studentNumber;
    }
     public String getName(){
        return studentName;
     }
     public void enterMarks(int marksForEnglish, int marksForMaths, int marksForScience){
        markForEnglish = marksForEnglish;
         markForMaths = marksForMaths;
         markForScience = marksForScience;
     }

     public int getMathsMark(){
        return markForMaths;
     }
     public int getEnglishMark(){
       return markForEnglish;
     }
     public int getScienceMark(){
        return markForScience;
     }
     public double calculateAverageMark(){
        return  (markForMaths + markForEnglish + markForScience) / 3.0;
     }
     public static void setFee(double studentFee){
        fee = studentFee;
     }
    public static double getFee(){
       return fee;
    }

}
