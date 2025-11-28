class Dog {
   String name;
   Dog(String name) {
    this.name = name;
   
}
void whoAmI()
{
        // Print both "this" and thevariable reference
        System.out.println("thishashCode:" + System.identityHashCode(this));
        System.out.println("Myname: " + this.name);
   
}
}
public class TestDog{
   public static void main(String[] args) {
        Dog d1 = new Dog("Tommy");
        Dog d2 = new Dog("Rocky");
        System.out.println("d1hashCode:" + System.identityHashCode(d1));
        d1.whoAmI();
        System.out.println();
        System.out.println("d2hashCode:" + System.identityHashCode(d2));
        d2.whoAmI();
   
}
}