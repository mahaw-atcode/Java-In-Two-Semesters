package firstSemester.chapter8;

public class SensorTester{
    public static void main (String [] args){


        Sensor sensor1 = new Sensor(15);

        System.out.println(sensor1.getPressure());
        System.out.println(sensor1.setPressure(25));
        System.out.println(sensor1.getPressure());


    }
}
