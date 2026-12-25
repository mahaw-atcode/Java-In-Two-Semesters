package firstSemester.chapter4;

public class Chapter43 {
    public static void main(String[] args) {


        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
//          Code for #3 b)

        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= 3; j++) {
                if(i == 3 || i ==4){
                    for(int k = 1; k <= 3; k++){
                        System.out.print("*");
                    }
                }
                else{   System.out.print("*"); }

            }
            System.out.println();
        }

//        code for part 3 c

        for (int i = 4; i >= 1;   i--){
            for(int j =1;  j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
