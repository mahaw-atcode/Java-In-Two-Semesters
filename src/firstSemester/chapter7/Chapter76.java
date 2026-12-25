package firstSemester.chapter7;
// question 6 of chapter 7
import java.util.ArrayList;

public class Chapter76 {
        public static void main(String [] args){
            System.out.print("Enter the number of the rooms: ");
            int number = EasyScanner.nextInt();

            ArrayList <Oblong> rooms =  new ArrayList<> ();

            for (int i = 0; i < number; i++){
                System.out.println("Enter the length of room " + (i + 1));
                double length =EasyScanner.nextDouble();


                System.out.println("Enter the height of room " + (i + 1));
                double height  = EasyScanner.nextDouble();


                rooms.add(new Oblong(length, height));
            }

            System.out.println("for which room do you want to see area of? : (Enter from 1 - " +  rooms.size() + ")");
            int roomNumber = EasyScanner.nextInt();

            // Use .get() to retrieve objects from an ArrayList, adjusting for 0-based indexing
            Oblong selectedRoom = rooms.get(roomNumber - 1);

            System.out.println("Room " + roomNumber + " Dimensions: " +
                    selectedRoom.getLength() + " x " + selectedRoom.getHeight());
            System.out.println("Area: " + selectedRoom.calculateArea());

        }
    }


