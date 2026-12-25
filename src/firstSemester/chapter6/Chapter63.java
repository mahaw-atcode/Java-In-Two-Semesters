package firstSemester.chapter6;

import java.util.Scanner;

public class Chapter63 {
    public static void main(String[] args){

        double[] temperature ;
        temperature = enterTemps(); // call new version of this method
        displayTemps(temperature);
        wasHot(temperature);
    }

    // method to enter temperatures returns an array
     static double[] enterTemps()
    {
        Scanner keyboard = new Scanner(System.in);
        double[] temperatureOut = new double[7];
        for (int i = 0; i < temperatureOut.length; i++)
        {
            System.out.println("enter max temperature for day " + (i+1));
            temperatureOut[i] = keyboard.nextDouble();
        }
        return temperatureOut;
    }

    // this method is unchanged
    static void displayTemps(double[] temperatureIn)
    {
        System.out.println();
        System.out.println("***TEMPERATURES ENTERED***");
        System.out.println();
        for (int i = 0; i < temperatureIn.length; i++)
        {
            System.out.println("day "+(i+1)+" "+ temperatureIn[i]);
        }


    }
    // a method to display the day if the recorded temperature is above 18.
    static void wasHot( double [] dailyTemps){

        for (int i = 0; i < dailyTemps.length; i++)
            if(dailyTemps[i] >= 18 ){
                System.out.println("The temperature for day " + (i+1 ) +  "is" + dailyTemps[i]);
            }
    }

}

