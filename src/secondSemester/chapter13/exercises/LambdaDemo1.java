package chapter13.exercises;

import chapter13.Checkable;

public class LambdaDemo1
{
    public static void main(String [] args) {
        // Create test customers
        Customer customer1 = new Customer("A124", "John", 100); // valid (Letter + 3 digits)
        Customer customer2 = new Customer("D10", "Dany", 200);  // invalid (Too short)

        // Check customer1 using a lambda expression
        System.out.println("customer1 is " + checkValidity(() -> {
            String id = customer1.getCustomerId();
            if (id == null || id.length() != 4) return false;
            if (!Character.isLetter(id.charAt(0))) return false;
            for (int i = 1; i <= 3; i++) {
                if (!Character.isDigit(id.charAt(i))) {
                    System.out.println("The ID must be a letter followed by digits");
                    return false;
                }
            }
            return true;
        }));

        // Check customer2 using a lambda expression
        System.out.println("customer2 is " + checkValidity(() -> {
            String id = customer2.getCustomerId();
            if (id == null || id.length() != 4) return false;
            if (!Character.isLetter(id.charAt(0))) return false;

//            for (int i = 1; i <= 3; i++) {
//                if (!Character.isDigit(id.charAt(i))) {
//                    return false;
//                }
//            }
//            return true;
            for (int i = 1; i <= 3; i++) {
                if (!Character.isDigit(id.charAt(i))) {
                    System.out.println("The ID must be a letter followed by digits");
                    return false;
                }
            }
            return true;
        }));
    }

    private static String checkValidity(Checkable objectIn) {
        if (objectIn.check()) {
            return "valid";
        } else {
            return "invalid";
        }
    }
}