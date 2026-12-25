package secondSemester.chapter15;

public class Book implements Comparable <Book> // notice generic type fixed to Book
{
    private String isbn;
    private String title;
    private String author;

    public Book(String isbnIn, String titleIn, String authorIn)
    {
        isbn = isbnIn;
        title = titleIn;
        author = authorIn;
    }

    public String getISBN()
    {
        return isbn;
    }

    public String getTitle()
    {
        return title;
    }

    public String getAuthor()
    {
        return author;
    }

    @Override
    public boolean equals (Object objIn)  // equals method must have this header
    {
        Book bookIn = (Book) objIn;  // type cast to a Book
        // check isbn
        return isbn.equals(bookIn.isbn);
    }


    @Override
    public String toString()
    {
        return "(" + isbn + "," + author + "," + title +")";
    }
    @Override
    // this is a suitable hashCode method for our Book class
    public int hashCode()
    {
        // derive hashcode by returning hashcode of ISBN string
        return isbn.hashCode();
    }

    // add a compareTo method
    @Override
    public int  compareTo(Book bIn)
    {
     // return isbn.compareTo(bIn.isbn); // compare ISBN numbers
        return Integer.valueOf(title.length()).compareTo(bIn.title.length());
    }
}
