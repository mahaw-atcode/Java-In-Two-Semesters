package secondSemester.chapter15;

import java.util.ArrayList;
import java.util.List;

public class NameStack
{
    private List<String> stack;

    // the methods

    public NameStack()
    {
        stack = new ArrayList<>();
    }
    // method to add an item to the top of the stack
    public void push(String itemName)
    {
        stack.add(itemName);
//        if(stack.isEmpty()) {
//
//        }
//        else{
//            stack.add(stack.size() -1,itemName);
//        }
    }

    // method to remove item from a stack
    public String pop()
    {
        if(stack.isEmpty()) {
            throw new NameStackException("Invalid operation! Can not remove an item from empty stack ");
        }
        else{
//            stack.remove(stack.size()-1);
//            return stack.get(stack.size()-1);
           return stack.remove(stack.size()-1);
        }
    }

    public int size()
    {
      return stack.size();
    }

    public boolean isEmpty()
    {
        return stack.isEmpty();
    }


    @Override
    public String toString()
    {
//        for(int i = 0; i < stack.size()-1; i++ )
//        {
//            stack.get(i);
//        }
//
//        return stack(i);


        //  this part is complete copy from gemini


        String result = "[";

        for (int i = 0; i < stack.size(); i++) {
            result += stack.get(i); // Append each name to our result string

            // Add a comma and space between elements, but not after the last element
            if (i < stack.size() - 1) {
                result += ", ";
            }
        }

        result += "]";
        return result; // Now the loop is done, and we safely return the accumulated String!
    }

    }


