package firstSemester.chapter6;

public class Chapter611 {
    public static void main (String []  args){

//
int [][]  triangle  ;
triangle = new int[][]{
        {0},
        {0, 1},
        {0, 1, 2},
        {0, 1, 2, 3}
};

 // for part b
        int max = triangle[0][0];
        for (int i = 0; i < triangle.length; i++ ){

            for (int j = 0 ; j < triangle[i].length; j++){
                if(triangle[i][j] > max){
                    max = triangle[i][j];
                }
            }

        }
        System.out.println("the maximum is " + max);








    }

}
