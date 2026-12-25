package secondSemester.chapter15;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookSortDemo3
{
    public static void main(String[] args)
    {
        // create three Book objects
        Book b1 = new Book("9999999999", "Clowning Around", "Joe King");
        Book b2 = new Book("2222222222", "Travel With Me", "Sandy Beach");
        Book b3 = new Book("4444444444", "Interior Design", "Anita Room");

        //create an empty list of books
        List<Book> bookList = new ArrayList<>();

        // add the three Book objects
        bookList.add(b1);
        bookList.add(b2);
        bookList.add(b3);

        // display the list after and before sorting
        System.out.println("***COMPARATOR DEMO***");
        System.out.println("\nBefore Sort\n"+bookList);

        // sort list using getISBN reference
        bookList.sort(Comparator.comparing(Book::getISBN));
        System.out.println("\nAfter ISBN sort\n" + bookList);

        //sort list using the getTitle method reference
        bookList.sort(Comparator.comparing(Book::getTitle));
        System.out.println("\nAfter Author sort\n" + bookList);

        //sort list using the getTitle method reference
        bookList.sort(Comparator.comparing(Book::getTitle));
        System.out.println("\nAfter Title sort\n" + bookList);





    }
}
