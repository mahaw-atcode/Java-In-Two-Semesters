package firstSemester.chapter8;
public class Sensor {
    private double pressure;

    public Sensor(){
        pressure = 0;
    }

    public Sensor(double initialPressure){

        this.pressure = initialPressure;
    }

     public boolean setPressure(double sensorPressure){
        if(sensorPressure >= 0){
            pressure = sensorPressure;
            return true;
        }
        else{
            return false;
        }
     }

     public double getPressure(){
      return pressure;
     }


}
