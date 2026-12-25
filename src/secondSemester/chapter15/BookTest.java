package secondSemester.chapter15;

import java.util.ArrayList;
import java.util.List;

public class BookTest
{
    public static void main (String[] args)
    {
        //create empty list to contain Book objects
        List<Book> books = new ArrayList<>();

        //create two Book objects
        Book b1 = new Book("9999999999", "Clowning Around", "Joe King");
        Book b2 = new Book("2222222222", "Travel With Me", "Sandy Beach");

        //add book Objects to list
        books.add(b1);
        books.add(b2);

        System.out.println(books);   // implicitly call toString method of List

        // check a book that is in the list
        boolean check = books.contains(new Book("9999999999", "Clowning Around", "Joe King"));

        // display result
        System.out.println(check);


    }

}
