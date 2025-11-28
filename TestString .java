public class TestString {
    public static void main(String[] args) {
        String s = "Hello";
 System.out.println(System.identityHashCode(s));
 
        s = s + " World";  // Creates new String object
 System.out.println(System.identityHashCode(s));

        s = s + " Java";   // Again creates new String object
 System.out.println(System.identityHashCode(s));
        System.out.println(s);
    }
}