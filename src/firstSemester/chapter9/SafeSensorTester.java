package firstSemester.chapter9;

public class SafeSensorTester {
    public static void main (String [] args){

        SafeSensor newSensor = new SafeSensor(10);


        System.out.println( newSensor.setPressure(8));// true
        System.out.println(newSensor.getPressure());//10 but why I was expecting 20
        System.out.println(newSensor.getMax());




    }
}
