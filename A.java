
package a;
public class A {
    
    void f() { 
        System.out.println("Af"); 
    }
    
    void f(String s) { 
        f(1, s); 
    }
    
    void f(String s, int n) { 
        System.out.println("Afsn: " + s + n); 
    }
    
    void f(int n, String s) { 
        System.out.println("Afns: " + n + s); 
    }
    
    void f(int n) { 
        System.out.println("Afn: " + n); 
    }
}