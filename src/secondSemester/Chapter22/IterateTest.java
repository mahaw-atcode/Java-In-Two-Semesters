package secondSemester.Chapter22;

import java.util.stream.Stream;

public class IterateTest
{
    public static void main(String[] args)
    {
        Stream<Integer> squares = Stream.iterate(1, n -> (n+1)).map(n-> n*n);
        squares.limit(40).forEach(System.out::println);
    }
}
