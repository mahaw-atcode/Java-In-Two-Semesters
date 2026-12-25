package firstSemester.chapter8;

public class StockItem {
    private final String stockNumber;
    private final String name;
    private double price;
    private int totalStock = 0;

    private static double salesTax; // code for #3 i)

    // the methods
    public StockItem(String stockNumber,String name,double price)
    {
        this.stockNumber = stockNumber;
        this.name = name;
        this.price = price;
// here I was thinking of making this statement " stockSize ++;"
// so every time a new stock is created, it increases the number of
// each item but thinking we will be having different items ,I commented it
    }

    public void setPrice(double itemPrice){
       this.price = itemPrice ;
    }
    public void increaseTotalStock(int newStockSize){
        totalStock = totalStock + newStockSize;
    }

    public String getStockNumber(){
      return stockNumber;
    }
    public String getName(){
        return name;
    }

    public int getTotalStock (){
        return totalStock ;
    }
    public double getPrice(){
        return price;
    }

    public double calculateTotalPrice(){
     return price * totalStock;
    }
    // code for #3 ii)
    public static void setSalesTax(double itemSalesTax){
        salesTax = itemSalesTax;
    }

}
