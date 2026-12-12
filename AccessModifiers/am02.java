package AccessModifiers;

public class am02 {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.name);
        s.display();
    }
}
// public members can be accessed from anywhere in the program, provided the class itself is accessible.

class Student {
    public String name = "mayank";
    public void display(){
        System.out.println(name);
    }
}

// Here:
// - name is public.
// - display() is public.
// - Both can be accessed outside the Student class.

// Notes
// - Accessible from any package.
// - Used when something needs to be available to other classes.
// - A public class can be accessed from other packages if imported and available on the classpath.