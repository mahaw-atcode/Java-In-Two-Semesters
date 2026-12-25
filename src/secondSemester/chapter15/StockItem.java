package secondSemester.chapter15;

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
    @Override
    public String toString() {
        return "(" + stockNumber + ", " + name + ", " + price + ")";
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof StockItem) {
            StockItem item = (StockItem) obj;
            return this.stockNumber.equals(item.getStockNumber());
        }
        return false;
    }
    @Override
    public int hashCode() {
        return stockNumber.hashCode();
    }

}
