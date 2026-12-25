package firstSemester.chapter7;

public class SampleProgram71 {
    public static void main(String[] args) {

        double length1 = setLength();
        double height1 = setHeight();
        Oblong oblong1 = new Oblong(length1,height1);

        double length2 = setLength();
        double height2 = setHeight();
        Oblong oblong2 = new Oblong(length2, height2);

        System.out.println("The area of oblong1 is " + oblong1.calculateArea());
        System.out.println("The area of oblong2 is " + oblong2.calculateArea());
    }

    static double setLength() {
        System.out.println("Enter the length: ");
        return EasyScanner.nextDouble();
    }

    static double setHeight() {
        System.out.println("Enter the height: ");
        return EasyScanner.nextDouble();
    }

}