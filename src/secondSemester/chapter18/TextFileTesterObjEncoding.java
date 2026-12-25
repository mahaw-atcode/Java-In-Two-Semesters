package secondSemester.chapter18;

import firstSemester.chapter7.EasyScanner;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TextFileTesterObjEncoding
{
    public static void main(String[] args)
    {
        char choice;

        // create an empty list to hold Cars
        List<Car> carList = new ArrayList<>();

        // read the list from file when the program starts
        readList(carList);

        // menu options
        do {
            System.out.println("\nText File Tester");
            System.out.println("1. Add a car");
            System.out.println("2. Remove a car");
            System.out.println("3. List all cars");
            System.out.println("4. Quit\n");
            choice = EasyScanner.nextChar();
            System.out.println();

            switch (choice) {
                case '1':
                    addCar(carList);
                    break;
                case '2':
                    removeCar(carList);
                    break;
                case '3':
                    listAll(carList);
                    break;
                case '4':
                    writeList(carList); // write to the file
                    break;
                default:
                    System.out.print("\nPlease choose a number from 1- 4 only\n ");
            }
        } while (choice != 4);
    }

    // method for adding a new car to the list
    static void addCar(List<Car> carListIn)
    {
        String tempReg;
        String tempMake;
        double tempPrice;

        System.out.print("Please enter the registration number: ");
        tempReg = EasyScanner.nextString();
        ;
        System.out.print("Please enter the make: ");
        tempMake = EasyScanner.nextString();
        System.out.print("Please enter the price: ");
        tempPrice = EasyScanner.nextDouble();
        carListIn.add(new Car(tempReg, tempMake, tempPrice));
    }

    /* method for removing car from the list
    in a real world application this would need to include some
    validation
     */
    static void removeCar(List<Car> carListIn)
    {
        int pos;
        System.out.println("Enter the position of the car to be removed: ");
        pos = EasyScanner.nextInt();
        carListIn.remove(pos - 1);
    }

    // method for listing details of all cars in the list
    static void listAll(List<Car> carListIn)
    {
        for (Car item : carListIn) {
            System.out.println(item.getRegistration()
                    + " "
                    + item.getMake()
                    + " "
                    + item.getPrice()
            );
        }
    }

    // method for  writing the file
    static void writeList(List<Car> carListIn)
    {
        // use try-with-resources to ensure file is closed safely
        try (
                /* create a FileWriter object, carFile, that handles the low-level
                details of writing  the list ot a file which we called  "Cars.txt" */
                FileOutputStream carFile = new FileOutputStream("Cars.txt");
                /* now create a printWriter object to wrap around carFile.
                This allows us to use high level functions such as println */
                ObjectOutputStream carWriter = new ObjectOutputStream(carFile);
        ) {
            // write each element of the list to the file
            for (Car item : carListIn) {
                carWriter.writeObject(item);
            }
        }

        // handle the exception thrown by the FileWriter methods
        catch (IOException e) {
            System.out.println("There was a problem writing  the file");
        }

    }


//     static void readList(List<Car> carListIn)
//    {
//        String tempReg;
//        String tempMake;
//        String tempStringPrice;
//        double tempDoublePrice;
//        boolean eof = false;
//
//        // use try-with-resources to ensure file is closed safely
//        try(
//
//    FileInputStream carFile = new FileInputStream("Cars.txt");
//
//    ObjectInputStream carStream = new ObjectInputStream(carFile);
//        )
//    {
//        Car tempCar = (Car)carStream.readObject();
//        tempReg = carStream.readLine();
//
//        while (eof != true) // a null string indicates end of file
//        {
//            try{
//
//                carListIn.add(tempCar);
//                tempCar = (Car)carStream.readObject();
//            }
//
//            catch(EOFException e)
//            {
//                eof =true;
//            }
//
//
//
//        }
//
//    }
//
//    // handle the exception thath is thrown by the FileReader constructor if hte file is not found
//        catch(FileNotFoundException e)
//    {
//        System.out.println("\nNo file was read");
//    }
//
//    // handle the exception thrown by the FileReader methods
//        catch(IOException e) {
//    System.out.println("\nThere was a problem reading the file");
//}
//
//}
//



//
//
//    // handle the exception thath is thrown by the FileReader constructor if hte file is not found
//        catch(FileNotFoundException e)
//    {
//        System.out.println("\nNo file was read");
//    }
//
//    // handle the exception thrown by the FileReader methods
//        catch(IOException e) {
//    System.out.println("\nThere was a problem reading the file");
//
//
//}





    /* ai code !!!!!!!!!!*/
    static void readList(List<Car> carListIn)
    {
        boolean eof = false;

        // use try-with-resources to ensure file is closed safely
        try (
                FileInputStream carFile = new FileInputStream("Cars.txt");
                ObjectInputStream carStream = new ObjectInputStream(carFile);
        )
        {
            while (!eof)
            {
                try {
                    // Read the object, cast it to Car, and add it to the list
                    Car tempCar = (Car) carStream.readObject();
                    carListIn.add(tempCar);
                }
                catch (EOFException e) {
                    // End of file reached, exit the loop cleanly
                    eof = true;
                }
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("\nNo file was read (File not found yet)");
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("\nThere was a problem reading the file");
        }
    }
}


/*
    writing text
#wrapping....PrintWriter(FileWriter)
 PrintWriter obj.print() or println()


  reading text
 # wrapping ----- Buffered(FileReader);
   BufferedReader obj.ReadLine();
 */



