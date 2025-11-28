
import java.util.Scanner;
public class Password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pass = sc.nextLine();
        int digits = 0;
        int upper = 0;
        int lower = 0;
        int special = 0;
        boolean hasSpace = false;
         for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);

            if (Character.isDigit(c)) digits++;
            else if (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lower++;
            else if (c == ' ') hasSpace = true;
            else special++; 
        }
        if (pass.length() >= 8 &&
            digits >= 2 &&
            upper >= 1 &&
            lower >= 1 &&
            special >= 1 &&
            !hasSpace) {

            System.out.println("Password is VALID");
        } else {
            System.out.println("Password is INVALID");
        }
    }
}
