package secondSemester.chapter23;

import java.io.*;
import java.net.Socket;

public class AdditionServerThread extends Thread
{
    private int id;
    private static int totalConnections;
    private final int port = 8901;

    // declare a "general" socket
    private final Socket connection;

    // declare low level and high level objects for input
    private InputStream inStream;
    private DataInputStream inDataStream;

    // declare low level and high level objects for output
    private OutputStream outStream;
    DataOutputStream outDataStream;

    // declare other variables
    private String client;
    private int first, second, sum;
    private boolean connected;

    public AdditionServerThread(Socket socketIn)
    {
        connection = socketIn;
    }

    @Override
    public void run()
    {
        try
        {
            connected = true;
            System.out.println("connection established");
            totalConnections++;  // increase the total number of connections
            id = totalConnections; // assign an id

            // create an input stream from the client
            inStream = connection.getInputStream();
            inDataStream = new DataInputStream(inStream);

            // create an output stream from the client
            outStream = connection.getOutputStream();
            outDataStream = new DataOutputStream(outStream);

            // wait for a string from the client
            client = inDataStream.readUTF();
            System.out.println("Address of client: " + client);

            while(connected)
            {
                // read an integer from the  client
                first = inDataStream.readInt();
                System.out.println("First number received from connection " + id + ": " + first);

                // read an integer from the client
                second = inDataStream.readInt();
                System.out.println("Second number received from connection " + id + ": " + second );

                // send the sum to the client
                outDataStream.writeInt(sum);
            }
        }
        catch(IOException e)
        {
            connected = false;
        }
    }


}
