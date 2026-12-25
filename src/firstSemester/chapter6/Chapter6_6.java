package firstSemester.chapter6;

import java.util.Scanner;

public class Chapter6_6{
    static Scanner scanner  = new Scanner(System.in);
    public static void main(String[] args) {
        displayPrice(enterPrice());

        converter(enterPrice());

    }
    static double []  enterPrice (){

        double[] arrayPrice = new double [5];
        for (int i = 0 ; i < 5; i++) {
            System.out.println("Enter the price of product " + (i+1) + ": ");
            arrayPrice[i] = scanner.nextDouble();
    }
     return arrayPrice;
    }
    static void displayPrice (double [] arrayPrice){
        for(double price : arrayPrice){
            System.out.println(price);
        }
    }

    static double [] converter (double [] priceOfProducts){
        System.out.println("Enter the exchange rate for pound to dollar: ");
        double rate = scanner.nextDouble();
        scanner.nextDouble();
        for(double price : priceOfProducts ){
            price *= rate;
        }
        for (double price : priceOfProducts){
            System.out.println(price);

        }
        return priceOfProducts;

    }

}
