package Exceptions;

public class exc04 {
    public static void main(String[] args) {
        try{
            int[] arr = {10,20,30};
            int res = 10 / 0;
            System.out.println(res);
            System.out.println(arr[5]);
        }
        catch(ArithmeticException e){
            System.out.println("Div by zero");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index!");
        }
        catch(Exception e){
            System.out.println("something went wrong!");
        }
    }
}
// Multiple Catch Blocks
// Sometimes different statements can generate different exceptions.

// Division by zero! output
// Why didn't the second catch execute?
// Because once the first exception occurs, Java transfers control to the matching catch block.
// The remaining statements inside try are skipped.

// Important Rule: Catch Block Order
// Always place specific exceptions before general exceptions.
// Why?
// Exception is the parent class of ArithmeticException.
// If we catch the parent first, the child catch block becomes unreachable.

// Multi-Catch (Java 7+)
// You can also handle multiple exceptions using a single catch block.
// try {
//     int a = 10 / 0;
// }
// catch (ArithmeticException | NullPointerException e) {
//     System.out.println("Exception occurred!");
// }