package secondSemester.chapter15;

public class CarRegisterTester
{
    public static void main(String [] args)
    {
        CarRegister carPark = new CarRegister(100);

        carPark.givePermit("12345");
        carPark.givePermit("45678");
        carPark.givePermit("45674");

        carPark.recordParking("12345");
        carPark.recordParking("45678");
        carPark.recordParking("45674");


        carPark.recordExit("45674");


        System.out.println("12345 is parked : " + carPark.isParked("12345"));
        System.out.println( "full state: " + carPark.isFull());
        System.out.println(carPark.numberParked ());
        System.out.println(carPark.getParked());
        System.out.println("Parking capacity: " + carPark.getCapacity());



    }
}
