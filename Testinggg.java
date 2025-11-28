public class Testinggg{
	public static void main(String[] args){
		String s="Java";
		System.out.print("before" +s);
		System.out.println("Identityhashcode:" +System.identityHashCode(s));
		s = s+"Programming";
		System.out.println("After change"+s);
		System.out.println("Identityhashcode:" +System.identityHashCode(s));
	}
}