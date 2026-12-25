import firstSemester.chapter7.EasyScanner;

public static class CircularShape1 {
    private double radius;

    public  CircularShape1(double radius){
        this.radius = radius;
    }
    public  CircularShape1(){

    }


    public void setRadius(double radius){
        this.radius = radius;
}
public double getRadius(){
     return radius;
}
public double calculateArea(){
        return  Math.PI * (radius * radius);
        // or 3.14 * radius * radius;
}

public double calculateCircumference(){
   return 2 * Math.PI * radius;
}
    // code for #1 b)
public double calculateDiameter(){
        return 2 * radius;
    }
}
// code for #1 c)
public static void main (String [] args){

    CircularShape1 circle1 = new CircularShape1();
    // I didnt wanted to make the circularsahpe1 class static the compiler thrws an errr of cannot be referenced from static context when i created a new object of it in the mai nmethod
    System.out.println("Enter the radius");
    double radius = EasyScanner.nextDouble();
    circle1.setRadius(radius);
    System.out.println("The area is "+ circle1.calculateArea());
    System.out.println("The circumference is " + circle1.calculateCircumference());
    System.out.println("The diameter is " + circle1.calculateDiameter());

    System.out.println("Enter a new radius ");
     radius  = EasyScanner.nextDouble();
     // here I just copied and pasted the above code
    circle1.setRadius(radius);
    System.out.println("The area is "+ circle1.calculateArea());
    System.out.println("The circumference is " + circle1.calculateCircumference());
    System.out.println("The diameter is " + circle1.calculateDiameter());


    // the above is the code i implemented for # a to d

}
