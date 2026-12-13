package Static;

public class static02 {
    public static void main(String[] args) {
        College.showCollegeName();
        // cal the method using the class name
    }
}
// Static method

// belongs to the class rather than an object
// we can call the static method without creating the object

class College{
    static void showCollegeName(){
        System.out.println("Chitkara Uni");
    }
}