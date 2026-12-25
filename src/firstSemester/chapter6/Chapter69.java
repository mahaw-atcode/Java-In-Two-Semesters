package firstSemester.chapter6;

public class Chapter69 {
    public static void main(String[] args) {
int numOfLate = 0 ;
     int [][] late = new int [52][7];
     for (int i =0 ; i  < late.length; i++){
         for (int j = 0; j < 7; j++){
             if (late[i][j] >= 2){
                numOfLate ++;
             }
         }
     }

     /*

static double  max (double[][]temperatureIn){
int result = double[0][0] ;//.....
for (int i = 0; i < temperature.length; j++
   for(int j = 0; j < temperature[i]; j++){
if( temperature[i] > result){
result = temperature[i];}}}
return result;}




     static double max(double[][] temperatureIn) {
    // Initialize with the first element of the 2D array
    double result = temperatureIn[0][0];

    // Loop through the rows
    for (int i = 0; i < temperatureIn.length; i++) {
        // Loop through the columns of the current row
        for (int j = 0; j < temperatureIn[i].length; j++) {
            // Check the specific element at row i, column j
            if (temperatureIn[i][j] > result) {
                result = temperatureIn[i][j];
            }
        }
    }
    return result;
}
      */

















    }
}