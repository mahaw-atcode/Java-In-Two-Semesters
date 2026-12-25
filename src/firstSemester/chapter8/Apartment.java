package firstSemester.chapter8;
import firstSemester.chapter7.Oblong;
import java.util.ArrayList;

 public class Apartment {
    private ArrayList<Oblong> rooms = new ArrayList<> ();

     public Apartment() {

     }

     public boolean add(Oblong room) {
         rooms.add(room);
         return true;
     }

     public double getRoomArea(int roomNumber) {
         if (roomNumber < 0 || roomNumber > rooms.size()) {
             return -999;
         }
         return rooms.get(roomNumber).calculateArea();
     }

     public double getRoomLength(int roomNumber) {
         if (roomNumber < 0 || roomNumber > rooms.size()) {
             return -999;
         }
         return rooms.get(roomNumber).getLength();
     }

      public double getRoomHeight(int roomNumber){
          if (roomNumber < 0 || roomNumber > rooms.size()) {
              return -999;
          }
          return rooms.get(roomNumber).getHeight();
      }

}