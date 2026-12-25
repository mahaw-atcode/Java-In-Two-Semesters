package chapter13.exercises;



public class AnonymousClassDemoVersion1
{
    public static void main (String [] args)
    {

        CheckableCustomer customer1 = new CheckableCustomer("D10","Dany", 200)
        {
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
                    System.out.println("ID length can not be less than or greater than 4");
                    return false;
                } else if (!(isLetter || isNumber)) {
                    System.out.println("The ID must be a letter followed by  digits");
                    return false;
                } else {
                    return true;
                }
            }




        };




        CheckableCustomer customer2 = new CheckableCustomer("A124","John",100)    // anonymous object 2
        {
            @Override
            public boolean check()
            {
                String id = getCustomerId();
                boolean idLength = id.length() == 4;
                boolean isLetter  = Character.isLetter(id.charAt(0));;
                boolean isNumber = false;

                if(idLength){
                    for(int i =1;i <= 3; i++) // started from 1 since the characters after
                    // the letter have to be digits
                    {
                        isNumber = Character.isDigit(id.charAt(i));

                    }
                }

                if(!idLength)
                {
                    System.out.println("ID length can not be less than or greater than 4");
                    return false;
                }
                else if(!(isLetter || isNumber))
                {
                    System.out.println("The ID must be a letter followed by  digits");
                    return false;
                }
                else
                {
                    return true;
                }
            }
        };




        System.out.println("account1 is " + checkValidity(customer1));


        System.out.println("account2 is " + checkValidity(customer2));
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
