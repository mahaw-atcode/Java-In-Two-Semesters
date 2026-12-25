package chapter13.exercises;

import firstSemester.chapter11.Oblong;

public class AnonymousClassDemoVersion2
{
    public static void main (String [] args) {




        System.out.println(" Customer1 ID is " + checkValidity(new CheckableCustomer("A124","John",100) {
            @Override
            public boolean check() {
                String id = getCustomerId();
                boolean idLength = id.length() == 4;
                boolean isLetter = Character.isLetter(id.charAt(0));
                ;
                boolean isNumber = false;

                if (idLength) {
                    for (int i = 1; i <= 3; i++) // started from 1 since the characters after
                    // the letter have to be digits
                    {
                        isNumber = Character.isDigit(id.charAt(i));

                    }
                }


                if (!idLength) {
                    System.out.println(getName() + "ID length can not be less than or greater than 4");
                    return false;
                } else if (!(isLetter || isNumber)) {
                    System.out.println("The ID must be a letter followed by  digits");
                    return false;
                } else {
                    return true;
                }
            }

                                                        }

        ));








        // this checks that the sides are not equal
        System.out.println( "customer2 ID  is " + checkValidity(new CheckableCustomer("D10","Dany", 200) {
            @Override
            public boolean check() {
                String id = getCustomerId();
                boolean idLength = id.length() == 4;
                boolean isLetter = Character.isLetter(id.charAt(0));
                ;
                boolean isNumber = false;

                if (idLength) {
                    for (int i = 1; i <= 3; i++) // started from 1 since the characters after
                    // the letter have to be digits
                    {
                        isNumber = Character.isDigit(id.charAt(i));

                    }
                }


                if (!idLength) {
                    System.out.println(getName() + "'s ID length can not be less than or greater than 4");
                    return false;
                } else if (!(isLetter || isNumber)) {
                    System.out.println("The ID must be a letter followed by  digits");
                    return false;
                } else {
                    return true;
                }
            }
                                                        }

        ));
    }

    private static String checkValidity(CheckableCustomer objectIn) {
        if (objectIn.check())
        {
            return "valid ";
        }
        else
        {
            return "invalid";
        }

    }
}

