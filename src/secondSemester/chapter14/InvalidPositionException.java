package secondSemester.chapter14;

//public class InvalidPositionException extends Exception
public class InvalidPositionException extends RuntimeException
{
    InvalidPositionException(String message)
    {
        super(message);
    }
}
