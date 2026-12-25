package secondSemester.chapter15;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookSortDemo4
{
    public static void main(String[] args)
    {
        Book b1 = new Book("1234567891011","Harry Potter", "J.K Rowling");
        Book b2 = new Book("1110987654321", "Max Einstein", "James Patterson");

        List<Book> books = new ArrayList<>();

        books.add(b1);
        books.add(b2);

        System.out.println(books.contains(new Book("1234567891011","Harry Potter", "J.K Rowling")));
        System.out.println( "Equality: " + b1.equals(new Book("1234567891011","Harry Potter", "J.K Rowling")));

       books.sort(Comparator.comparing(Book::getTitle));
       books.sort(Comparator.naturalOrder());



        // Part (b): Sort using comparing() and naturalOrder()
        // together based on title length
        books.sort(Comparator.comparing(book -> book.getTitle().length(), Comparator.naturalOrder()));
    }
}
