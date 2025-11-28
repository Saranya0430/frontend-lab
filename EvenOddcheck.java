import java.util.Scanner;

public class EvenOddCheck {
    public static boolean isEven(int num) {
        return num % 2 == 0;   
    }

    public static void checkEvenOdd(int num) {
        if (isEven(num)) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        checkEvenOdd(number);
    }
}
