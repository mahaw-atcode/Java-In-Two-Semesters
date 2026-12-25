package secondSemester.chapter15;

import java.util.ArrayList;
import java.util.List;

public class CodeWritingClass1
{
    public static void main(String[] args) {
    // the type is given as 'List' not 'ArrayList'
    List<String> printQ = new ArrayList<>();

        printQ.add("myLetter.doc");
        printQ.add("myFoto.jpg");
        printQ.add("results.xls");
        printQ.add("chapter.doc");

         // will not compile as 'printQ' can hold Strings Only!
        // add(new Oblong(10,20));
        printQ.add(0,"importantMemo.doc"); //inserts into front of the queue

        printQ.set(4, "newChapter.doc");

        printQ.set(printQ.size()-1, "newChapter.doc"); // last position is size-1

        int index = printQ.indexOf("myFoto.jpg"); //check index of job
        if(index != -1)  // check object is in list
        {
            System.out.println("myFoto.jpg is at index position " + index);
        }
        else // when job is not in the list
        {
            System.out.println("myFoto.jpg not in list");
        }

        printQ.remove(2);
        System.out.println(printQ.remove("myFoto.jpg"));
        System.out.println();

        System.out.println("First job is " + printQ.get(0));

        System.out.println();


        if (printQ.contains("poem.doc")) //check if value is in list
        {
            System.out.println("poem.doc is int the list");
        }
        else
        {
            System.out.println("poem.doc is not in the list");
        }

        System.out.println();
        System.out.println();


//        for(String item: printQ) //iterate through all items in the list
//        {
//            if(item.endsWith(".doc")) //check extension of the job ID
//            {
//                System.out.println(item);  //display this item
//            }
//        }
        System.out.println();
        System.out.println();
        System.out.println();




        System.out.println("printQ: " + printQ);
//        System.out.println("The loop produces the following output ");

        //remember second item in list is  at index 1!
//        for(int pos  = 1 ; pos < printQ.size(); pos++)
//        {
//            System.out.println(printQ.get(pos));  // retrieve item in printQ
//        }
        System.out.println();

        //ends with lambda expression

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

        //using a forEach loop to iterate thorughg a list
        printQ.forEach(item ->
        {
            if(item.endsWith(".doc"))  //check extension of the job ID
            {
                System.out.println(item ); //display this item
            }
        });











       // System.out.println(printQ); // implicit call  to the toString method

}

    // this method receives a List<String> object
//    public void someMethod (List<String> printQIn)
//    {
//        //some code goes here
//    }

}
