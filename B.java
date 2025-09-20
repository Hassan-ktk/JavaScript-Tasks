
package a;

class B extends A {
    void f(int n) 
    { 
        System.out.println("Bfn: " + n); 
    }
    void f(String s, int n) 
    { 
        System.out.println("Bfsn: " + s + n); 
    }
}