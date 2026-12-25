package firstSemester.chapter7;

public class Chapter75 {
    public static void main(String [] args){
        System.out.print("Enter the number of the rooms: ");
        int number = EasyScanner.nextInt();

        Oblong [] rooms =  new Oblong [number];

for (int i = 0; i < rooms.length; i++){
    System.out.println("Enter the length of room " + (i + 1));
    double length =EasyScanner.nextDouble();

    System.out.println("Enter the height of room " + (i + 1));
    double height  = EasyScanner.nextDouble();


    rooms[i] = new  Oblong (length,height);

}

        System.out.println("for which room do you want to see area of? : (Enter from 1 - " +  rooms.length + ")");
int roomNumber = EasyScanner.nextInt();

        System.out.println(rooms[roomNumber].calculateArea());

    }
}
