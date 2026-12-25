package secondSemester.chapter16;

import java.util.Arrays;

public class myClass
{
    public static void main(String[] args)
    {
        double median;
        int[] num1 = {1,8,9, 5};
        int[] num2 = {2, 3,6, 4};

        int total = num1.length + num2.length;
        int [] combined = new int [total];

        for (int i = 0; i < num1.length; i++)
        {
            combined[i] = num1[i];
        }
        System.out.println("Array before combined " + Arrays.toString(combined));

        int index = num1.length;
        for (int i = 0; i < num2.length; i++)
        {
            combined[index] = num2[i];
            index++;

        }
        System.out.println("Array before sorted: " + Arrays.toString(combined));
        Arrays.sort(combined);

        System.out.println("Array after sorted: " + Arrays.toString(combined));

        double sum  =0;
        int n = total-1;


        for(int num: combined)
        {
            sum+=num;
        }

        if(total %2 != 0)
        {
            median = combined[(n-1)/2];
        }
        else
        {
            median = (double) ( combined[n / 2] + combined[(n/2) + 1] ) /2;
        }



        System.out.println("the median is : " + median);
    }


}
