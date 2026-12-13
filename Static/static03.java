package Static;

public class static03 {
    public static void main(String[] args) {
        
    }
}
// Rules
// 1. static methods can direct access the static vars
class Demo{
    static int x = 1;
    static void showX(){
        System.out.println(x);
    }
    
    // 2. static methods cant direct access the non static vars
    int y = 2;
    static void showY(){
        // System.out.println(y); Error
    }
    // non static var belong to the object, and a static method belong to the class
    // it doesnt req any object

    // 3. static methods cant call non static methods
    void showNone(){
        System.out.println("None");
    }
    static void showConcrete(){
        // showNone(); // ERROR
    }

    // 4. Cant use  this keyword inside a static method
    static void showThis(){
        // System.out.println(this.y);  // ERROR
    }
    // this refer to current object , but a static method doesnot belong to any object
}
