package firstSemester.chapter8;

import firstSemester.chapter7.Oblong;
public class ApartmentTester {
    public static void main (String [] args){
        Oblong livingRoom = new Oblong(7 , 10);
        Oblong bedRoom = new Oblong(8 , 11);
        Oblong kitchen = new Oblong(9 , 10);
        Apartment newRoom = new Apartment();

    newRoom.add(livingRoom);
    newRoom.add(bedRoom);
    newRoom.add(kitchen);
        System.out.println(newRoom);
        System.out.println(newRoom.getRoomArea(0));
        System.out.println(newRoom.getRoomLength(1));
        System.out.println(newRoom.getRoomHeight(2));



    }
}
