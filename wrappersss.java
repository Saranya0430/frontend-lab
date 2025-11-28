public class wrappersss{
	public static void main(String[] args){
		int s= 10;
		double b = 20;
		Integer sobj = Integer.valueOf(s);
		Integer bobj = Integer.valueOf(b);
		if(sObj instanceof Integer)
		{
		System.out.println("object of integer is created");
		}
		if(bObj instanceof Double)
		{
		System.out.println("object double is created");
		}

	}
}