package secondSemester.chapter18;

import firstSemester.chapter7.EasyScanner;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TextFileTester2
{
    public static void main(String[] args)
    {
        char choice;                                                            // char---- choice

        // create an empty list to hold cars
        List<Car> carList = new ArrayList<>();                                 // ArrayList --- carList

        // read the list from the file when the program starts
        readList(carList);

        // menu options
        do {
            System.out.println("\nText File Tester");
            System.out.println("1. Add a car");
            System.out.println("2. Remove a car ");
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
                    writeList(carList);  // write  to the file
                    break;
                default:
                    System.out.print("\nPlease choose a number from 1 - 4 only\n ");
            }
        } while (choice != '4');
    }

    // method for adding a new car to the list
    static void addCar(List<Car> carListIn)
    {
        String tempReg;
        String tempMake;
        double tempPrice;

        System.out.print("Please enter the registration number: ");
        tempReg = EasyScanner.nextString();

        System.out.print("Please enter the make: ");
        tempMake = EasyScanner.nextString();

        System.out.print("Please enter the price: ");
        tempPrice = EasyScanner.nextDouble();

        carListIn.add(new Car(tempReg, tempMake, tempPrice));         // create a new car and add it to the carList
    }

    /* method for removing a car from the list.In a real application this would
    need to include some validation */
    static void removeCar(List<Car> carListIn)
    {
        int pos;
        System.out.print("Enter the position of the car to be removed: ");
        pos = EasyScanner.nextInt();
        carListIn.remove(pos - 1);                           // carList.remove(pos-1)
    }

    // method for listing details of all cars in the list
    static void listAll(List<Car> carListIn)
    {
        for (Car item : carListIn) {
            System.out.println(item.getRegistration()
                    + " "
                    + item.getMake()
                    + " "
                    + item.getPrice());
        }
    }

    static void writeList(List<Car> carListIn)
    {
        // use try - with - resources to ensure file is closed safely
        try (
                FileOutputStream carFile = new FileOutputStream("Cars.dat");
                ObjectOutputStream carStream = new ObjectOutputStream(carFile);
        ) {
            for (Car item : carListIn) {
                carStream.writeObject(item);
            }
        } catch (IOException e) {
            System.out.println("There was a problem writing  the file");
        }

    }

    static void readList(List<Car> carListIn)
    {
        boolean endOfFile = false;
        Car tempCar;

        // use try-with-resources to ensure file is closed safely
        try(
                // create a FileInputStream object, carFile
                FileInputStream carFile = new FileInputStream("Cars.dat");

                // create an ObjectInputStream object to wrap around carFile
                ObjectInputStream carStream  = new ObjectInputStream(carFile);
                )
        {
            // read the first (whole) object with the readObject method
            tempCar = (Car) carStream.readObject();
            while (endOfFile != true) {
                try {
                    carListIn.add(tempCar);

                    // read the next(whole) object with the readObject methdo
                    tempCar = (Car) carStream.readObject();
                }

                /* use the fact that the readObject throws an EOFException to check whether
                the end of file has been reached */ catch (EOFException e) {
                    endOfFile = true;
                }
            }
        }

        // handle the exception that is thrown by the FileReader constructor if the file is not found
        catch (FileNotFoundException e) {
            System.out.println("\nNO file was read");
        } catch (ClassNotFoundException e) // thrown by the readObject
        {
            System.out.println("\n Trying to read an object of unknown class");
        } catch (StreamCorruptedException e) // thrown by the constructor
        {
            System.out.println("\n Unreadable file format");
        }

        // handle the exception that is thrown by the FileReader methods
        catch (IOException e) {
            System.out.println("\nThere was a Problem reading the file");
        }
    }
}