package firstSemester.chapter10;
import java.text.DecimalFormat;
public class NumberFormatExample {
    public static void main (String [] args){
        double number = 4376.7863;
        DecimalFormat df1 = new DecimalFormat("###,##0.0#"); // 4,376.79
        DecimalFormat df2 = new DecimalFormat("###000.00");//4376.79
        DecimalFormat df3 = new DecimalFormat("00.0");//4376.8
        DecimalFormat df4 = new DecimalFormat("000000.00000");//004376.78630
        DecimalFormat df5 = new DecimalFormat("000,000.00####");//004,376.7863
        System.out.println(df1.format(number));
        System.out.println(df2.format(number));
        System.out.println(df3.format(number));
        System.out.println(df4.format(number));
        System.out.println(df5.format(number));

    }

}
