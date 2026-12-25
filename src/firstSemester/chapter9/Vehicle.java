package firstSemester.chapter9;

public class Vehicle {
    private final String  regNo;
    private final String make;
    private final int yearOfManufacture;
    private double value;


    public Vehicle(String regNo, String make, int yearOfManufacture,double value) {
        this.regNo = regNo;
        this.make = make;
        this.yearOfManufacture = yearOfManufacture;
        this.value = value;
    }

    public String getRegNo(){
        return regNo;
    }

    public String getMake(){
        return make;
    }

    public int getYearOfManufacture(){
        return yearOfManufacture;
    }

    public double getValue(){
        return value;
    }
    public void setValue(double valueIn){
        value = valueIn;
    }
    public int calculateAge(int currentYear){
        return currentYear - this.yearOfManufacture;
    }

}
