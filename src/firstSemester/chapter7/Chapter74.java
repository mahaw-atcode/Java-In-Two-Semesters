package firstSemester.chapter7;

public class Chapter74 {
    double amount;
    String name;
    int accountNO;
    double balance;



    public static void main (String [] args) {
        double balance;
       BankAccount account1 = new BankAccount("12345678", "John");
       BankAccount account2 = new BankAccount("12345679", "James");
        String response;

        do{
            System.out.print("Enter your account number: ");
            String number = EasyScanner.nextString();
            System.out.print("Enter the amount to deposit: ");
            double amount = EasyScanner.nextDouble();

            if (number.equals(account1.getAccountNumber())) {
                account1.deposit(amount);
                System.out.println("your balance is " + account1.getBalance());
            }
            else if (number.equals(account2.getAccountNumber())) {
                account2.deposit(amount);
                System.out.println("your balance is " + account2.getBalance());
            }
            else {
                System.out.println("Enter the correct account number");
            }

            System.out.print("Do you want to make more deposits?(Enter yes/no: ");
             response = EasyScanner.nextString();

       } while(response.equalsIgnoreCase("yes"));

        System.out.println(account1.getAccountNumber());
        System.out.println(account1.getBalance());
        System.out.println( account1.getAccountName());

        System.out.println(account2.getAccountNumber());
        System.out.println(account2.getBalance());
        System.out.println( account2.getAccountName());




    }

}
