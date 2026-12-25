package firstSemester.chapter8;

public class IncubatorTester {
    public static void main (String [] args){
        Incubator incubator = new Incubator();

        System.out.println(incubator.getTemperature());
        incubator.increaseTemperature();
        System.out.println(incubator.getTemperature());
        incubator.decreaseTemperature();
        System.out.println(incubator.getTemperature());

    }
}
