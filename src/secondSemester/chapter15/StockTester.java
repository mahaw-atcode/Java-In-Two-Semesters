package secondSemester.chapter15;

import java.util.HashSet;
import java.util.Set;

public class StockTester
{
    public static void main(String[] args)
    {
        Set<StockItem>stockSet = new HashSet<>();
        StockItem stock1 = new StockItem("1","harryPotter", 10);
        StockItem stock2 = new StockItem("2","Laptop", 2000);
        StockItem stock3 = new StockItem("3","charger", 30);
        StockItem stock4 = new StockItem("4","Earpad", 100);
        StockItem stock5 = new StockItem("5","Notebook", 15);


        stockSet.add(stock1);
        stockSet.add(stock2);
        stockSet.add(stock3);
        stockSet.add(stock4);
        stockSet.add(stock5);

        System.out.println(stockSet); // code for part b ,implicit call for to string()
// warning the equals and hashcode methods aren't overridden!!!!!!!!!
        System.out.println( "found status: " + stockSet.contains(stock1) );

    }


}
