package firstSemester.chapter6;

public class Chapter610 {
    public static void main(String[] args) {

char [][] magicSquare = {
        {'P', 'R', 'E', 'Y'},
        {'L', 'V', 'A', 'A' },
        {'O', 'V', 'E', 'R' },
        { 'T', 'E', 'N', 'D'}
        } ;

        displayRow(3,magicSquare );
        displayColumn(3, magicSquare);

    }
    static void displayRow(int rowNumber, char [][] magicSquare){
        System.out.println(magicSquare[rowNumber]);
    }

    static void displayColumn(int columNumber, char [][] magicSquare) {
        for (int i = 0; i < magicSquare.length; i++)
            for (int j = 0; j < magicSquare[i].length; j++) {
                if (j == columNumber) {
                    System.out.println(magicSquare[i][columNumber]);
                }
            }
       }
    }



 //


