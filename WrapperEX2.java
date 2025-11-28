//wrapper class to primitive 
public class WrapperEX2{
    public static void main(String[] args) {
        Integer num = Integer.valueOf(30);  // Wrapper object
        int value = num.intValue();         // Unboxing to primitive

        System.out.println("Wrapper object: " + num);
        System.out.println("Primitive Value: " + value);
    }
}