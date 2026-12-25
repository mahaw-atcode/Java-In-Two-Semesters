// This code is purely AI  generated code !!!

package firstSemester.chapter12;

import firstSemester.chapter11.Tenant;
import firstSemester.chapter11.TenantList;

import java.io.*;

public class TenantFileHandler {

    private static final String FILE_NAME = "hostel_records.dat";

    // Saves the records to a file
    public static void saveRecords(int numberOfRooms, TenantList list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeInt(numberOfRooms);
            out.writeObject(list);
        }
        catch (IOException e) {
            System.err.println("Error saving records: " + e.getMessage());
        }
    }

    // Reads the records from a file and populates the provided list
    public static void readRecords(TenantList list) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;                     // No previous records to load
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            int numberOfRooms = in.readInt();
            TenantList savedList = (TenantList) in.readObject();

            // Loop through the saved list and add each tenant to the current application's list
           // Assuming room numbers range from 1 to the max number of rooms
            for (int i = 1; i <= numberOfRooms; i++) {
                Tenant tenant = savedList.getTenant(i);
                if (tenant != null) {
                    list.addTenant(tenant);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading records: " + e.getMessage());
        }
    }
}