
package a;

public class Methods {
    public static void main(String[] args) {
        B b = new B();
        b.f();
        b.f(17);
        
        A c = new C();
        c.f(" hi ");
        c.f(331);
        c.f(17, " question ");
        c.f(" answer ", 42);
    }
}
