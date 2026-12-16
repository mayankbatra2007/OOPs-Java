package InnerClasses;

public class ic02 {
    public static void main(String[] args) {
        Outer.Inner obj = new Outer.Inner();
        obj.display();
        // no ouetr obj req
    }
}
// Static Nested Class
// A class declared inside another class using the static keyword is called a Static Nested Class.

// IMP**
// use static keyword
// we dont need an outer class object to create its object
// it can direct access only static members of the outer class
// it cannot access thebnon static memebers of the outer class

class Outer{
    static int x = 100;
    int y = 200;

    static class Inner{
        void display(){
            System.out.println(x);
            // System.out.println(y); // ERROR
        }
        void show(){
            Outer obj = new Outer();
            System.out.println(obj.y); // now its possible
        }
    }
}

// Why can't it access non-static variables directly?
// Because a static nested class doesn't belong to a particular outer class object.
// However, it can access non-static members through an explicitly created outer object.