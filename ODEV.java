import java.util.Scanner;
public class ODEV{
	public static void main(String[] args){
		Scanner sd = new Scanner(System.in);
		System.out.println("Enter you num:");
		int s = sd.nextInt();
		if (s%2==0){
		   System.out.println("its eve");
		}else{
		   System.out.println("Its odd");
		}
	}
}