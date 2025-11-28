import java.util.Scanner;
public class Week {
    public static void main(String [] args) {
        Scanner wk = new Scanner(System.in);  
        System.out.println("Enter the day of the week (1-7):");
        int num = wk.nextInt();

        if (num == 1) {
            System.out.print("Monday");
        } else if (num == 2) {
            System.out.print("Tuesday");
        } else if (num == 3) {
            System.out.print("Wednesday");
        } else if (num == 4) {
            System.out.print("Thursday");
        } else if (num == 5) {
            System.out.print("Friday");
        } else if (num == 6) {
            System.out.print("Saturday");
        } else if (num == 7) {
            System.out.print("Sunday");
        } else {
            System.out.print("Invalid day! Please enter 1–7.");
        }
    }
}




