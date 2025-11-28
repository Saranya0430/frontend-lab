public class wrapping{
    public static void main(String[] args) {
        int s = 10;
        double b = 20.0;

        Integer sObj = Integer.valueOf(s);  // Correct wrapper for int
        Double bObj = Double.valueOf(b);    // Correct wrapper for double

        if (sObj instanceof Integer) {
            System.out.println("Object of Integer is created");
        }

        if (bObj instanceof Double) {
            System.out.println("Object of Double is created");
        }
    }
}