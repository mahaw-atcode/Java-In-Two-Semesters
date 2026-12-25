package firstSemester.chapter9;

public class SecondHandVehicleTester {
    public static void main (String [] args){

        SecondHandVehicle newVehicle = new SecondHandVehicle("12345678", "Ford", 2026, 10000,1);

        System.out.println(newVehicle.getNumberOfOwners());
        System.out.println(newVehicle.hasMultipleOwners());
        System.out.println(newVehicle.getRegNo());
        System.out.println(newVehicle.getMake());








    }

}
