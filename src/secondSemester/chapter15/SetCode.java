package secondSemester.chapter15;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetCode
{
    public static void main(String[] args)
    {
        // creates an empty set of String objects
        Set<String> regNums = new HashSet<>();

        regNums.add("V53PLS");
        regNums.add("X85ADZ");
        regNums.add("L22SBG");
        regNums.add("W79TRV");

//        System.out.println();
//
//        System.out.println(regNums); // implicitly calling the toString method
//
//        System.out.println( );
//
//        System.out.println("Number of items in set: " + regNums.size());
//
//        System.out.println();
//        regNums.add("X85ADZ"); // this number is already in the set
//        System.out.println(regNums);

//        System.out.println();
//        System.out.println();
//        System.out.println();
//
//        boolean ok = regNums.add("X85ADZ"); // store boolean return value
//        if(!ok) //check if add method returned a value of false
//        {
//            System.out.println("item already in the set!");
//        }
//
//        System.out.println();
//        System.out.println();
//        System.out.println();
//
        boolean ok1 = regNums.remove("X85ADZ"); // store boolean return value
        System.out.println(ok1);


        System.out.println("regNums: " + regNums);
        System.out.println();
//        for (String item: regNums) //iterate though all items in 'regNums'
//        {
//            if(item.charAt(0) > 'T') //check first letter of registration
//            {
//                System.out.println(item ); //display this registartion
//            }
//        }

        System.out.println();
        System.out.println();

        regNums.forEach(item ->
        {
            if (item.charAt(0) > 'T') // check first letter of registration
            {
                System.out.println(item)  ; // display this registration
            }
        });
        System.out.println();

//        // this will compile but is not safe!
//        for(String item: regNums) // iterate through all items in 'regNums'
//        {
//            if(item.charAt(0) <= 'T') // check first letter of registration
//            {
//                regNums.remove(item); //remove this registration
//            }
//        }
//        regNums.remove(3); cant use index removing so ....

        /* an Iterator object can be used with a 'while' loop if we wish to
        iterate over a set and modify its contents
         */

        // first create an Iterator object as discussed before
        Iterator<String> elements = regNums.iterator();
        //repeatedly retrieve items as long as there are items to be retrieved
        while(elements.hasNext())
        {
            String item = elements.next(); //retrieve next element from set
            if(item.charAt(0) <= 'T')//check first letter of registration
            {
                elements.remove(); //call Iterator method to remove registration
            }

        }




    }
}
