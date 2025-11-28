import java.util.Scanner;

public class Numbers{
    public static void main(String[] args) {
        Scanner sara = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sara.nextInt();

        if (a > 0) {
            System.out.println("its +ve");
        } else if (a < 0) {
            System.out.println("its -ve");
        } else {
            System.out.println("error");
        }
    } // 
}     