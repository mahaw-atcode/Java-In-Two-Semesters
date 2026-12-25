package secondSemester.chapter15;

import firstSemester.chapter7.EasyScanner;

import java.util.HashMap;
import java.util.Map;

public class MapCode
{
    public static void main(String[] args)
    {
        Map<String, String> users = new HashMap<>();
        users.put("lauraHaliwell", "unicorn");
        System.out.println();

        if(users.containsKey("lauraHaliwell"))// check if ID taken
        {
            System.out.println("user ID already taken");
        }
        else // ok to use this ID
        {
            users.put("lauraHaliwell" , "uncorn");

        }
        // we can use  containsValue(value) if needed
        System.out.println("users: " + users);

        users.put("lauraHaliwell", "popcorn");
        System.out.println();
        System.out.println(users);


        System.out.println();
        System.out.println();





        System.out.print("enter user ID ");
        String idIn = EasyScanner.nextString(); //USER NAME REQUEST

        System.out.print("enter password: ");
        String passwordIn = EasyScanner.nextString(); // requires EasyScanner class

        // retrieve the actual password for this user
        String password = users.get(idIn);

        // passwords will be 'null' if the user name was invalid
        if(password != null)
        {
            if(passwordIn.equals(password)) //check password is correct
            {
                //allow access to company resource
            }
            else{
                System.out.println("INVALID PASSWORD!");
            }
        }
        else // no such user
        {
            System.out.println("INVALID USERNAME!");
        }
    }
}
