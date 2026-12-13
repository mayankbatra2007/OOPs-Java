package Static;

public class static04 {
    public static void main(String[] args) {
        System.out.println(Starter.count);
    }
}
// Static Block

// block of code that is executed only once when the class is loaded in memeory
// mainly used to intialise the static var

class Starter{
    static int count;
    static{
        count = 100;
        System.out.println("static block exec");
    }
}
// when clas loaded
// 1. static var get default value
// 2. static block exec
// 3. static value recieve the values
// 4. main method exec
// we can use multiple static blocks