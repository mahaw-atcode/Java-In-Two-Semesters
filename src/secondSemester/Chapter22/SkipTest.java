package secondSemester.Chapter22;

import java.util.stream.Stream;

public class SkipTest
{
    public static void main(String[] args)
    {
        String[] words = {"Hello", "world", "Code ", "greetings", "from", "peace"};
     Stream.of(words).skip(2).limit(words.length - 2).forEach(System.out::println);
    }

}
