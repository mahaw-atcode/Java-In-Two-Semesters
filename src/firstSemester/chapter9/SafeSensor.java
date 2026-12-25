package firstSemester.chapter9;

import firstSemester.chapter8.Sensor;

public class SafeSensor extends Sensor {

private double max;

// the constructors
public SafeSensor(double maxIn){
    super(10);
    max = maxIn;
}

public SafeSensor(double maxSafeValue,double initialPressure){
super(initialPressure);
max = maxSafeValue;
}

//    @Override
//   public boolean setPressure(double pressureIn){
//
//       if(pressureIn >= 0 && pressureIn <= max){
//           max = pressureIn;
//           return true;
//       }
//       else{
//           return false;
//       }
//   }
@Override
public boolean setPressure(double pressureIn) {
    // Use && so BOTH conditions must be true
    if (pressureIn >= 0 && pressureIn <= max) {
        // Call the parent class's setPressure to actually update the pressure
        super.setPressure(pressureIn);
        return true;
    } else {
        return false;
    }
}


   public double getMax() {
    return max;
   }




}
