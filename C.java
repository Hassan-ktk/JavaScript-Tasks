
package a;

class C extends B {
    void f(int n, String s) 
    { 
        System.out.println("Cfsn: " +n+s); 
    }
    
    void f(int n)
    { 
        f("hello", n); 
    }
}
