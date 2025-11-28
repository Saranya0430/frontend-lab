import java.util.Scanner;
public class Tnum {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        System.out.println("Enter num1:");
        int num1 = num.nextInt();

        System.out.println("Enter num2:");
        int num2 = num.nextInt();

        System.out.println("Enter num3:");
        int num3 = num.nextInt();

        if (num1 > num2) {
            if (num1 > num3) {
                System.out.println("The largest is: " + num1);
            } else {
                System.out.println("The largest is: " + num3);
            }
        } else {
            if (num2 > num3) {
                System.out.println("The largest is: " + num2);
            } else {
                System.out.println("The largest is: " + num3);
            }
        }
    }
}

			
