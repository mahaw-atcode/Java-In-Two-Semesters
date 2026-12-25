package firstSemester.chapter8;

public class Incubator {
    private int temperature;
    private static final int  MAX = 10;
    private static final int  MIN = -10;

public Incubator(){
   temperature = 5;
}
public int getTemperature(){
    return temperature;
}
public boolean increaseTemperature(){
    if(temperature <= MAX){
   temperature++;
   return true;
    }
    else{
        System.out.println("WARNING! temperature too hot");
    return false;
    }
}
public boolean decreaseTemperature(){

    if(temperature >= MIN){
    temperature--;
    return true;
    }
    else{
        System.out.println("WARNING! temperature too cold");
        return false;
    }


}


}