public class Testing{
	public static void main(String[] args){
		String s="Java";
		System.out.print("before" +s);
		System.out.prinln("Identityhashcode:" +System.identityHashCodes(s));
		s = s+"Programming";
		System.out.println("After change"+s);
		System.out.prinln("Identityhashcode:" +System.identityHashCodes(s));
	}
}