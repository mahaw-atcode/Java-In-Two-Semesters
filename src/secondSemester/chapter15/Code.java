package secondSemester.chapter15;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;



public class Code
{
    static Set<String> regNums = new HashSet<>();
    public static void main (String[] args)
    {
        Iterator<String> elements = regNums.iterator();
        String item = elements.next();
        while(elements.hasNext())
        {
            elements.remove();

        }

    }
}
