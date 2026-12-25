package firstSemester.chapter7;

public class Chapter72 {
    public static void main (String [] args){
        String codeName, confirm;


        System.out.print(" Enter your code name: ");
        codeName = EasyScanner.nextString();

        while(codeName.length() <= 6 || codeName.endsWith("Agent") || !(codeName.charAt(codeName.length() - 1 ) == ('X'))) {
            System.out.println("INVALID CODENAME");
            System.out.print(" Enter your code name: ");
            codeName = EasyScanner.nextString();
        }
    System.out.print(" Enter your code name again to confirm: ");
    confirm = EasyScanner.nextString();

    if(codeName.equals(confirm)){
        System.out.println("CODE NAME CONFIRMED");
    }
    else{
        System.out.println("CODE NAME MIS-MATCH");
    }



    }
}
