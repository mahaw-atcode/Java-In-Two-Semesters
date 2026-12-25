package chapter13;

 public class Ball implements Calculatable
 {
   private double radius;

    public Ball (double radiusIn)
    {
        radius = radiusIn;
    }


    @Override
     public double calculateVolume()
    {
        // uses the constant PI and the method pow from java.MATH package
        return (4 * Math.PI * Math.pow(radius, 3)) / 3;
    }

 }
