package WarpperClasses;

public class wc02 {
    public static void main(String[] args) {
        // Boxing
        int num = 10;
        Integer obj = Integer.valueOf(num);// converts it into an Integer object.
        System.out.println(obj); // obj -> ref of object

        // Unboxing
        Integer newObj = Integer.valueOf(20);
        int num2 = obj.intValue();//  extracts its primitive integer value.
        System.out.println(newObj+" "+ num2);
    }
}
// Boxing and Unboxing

// Boxing
// Boxing means converting a primitive data type into its corresponding wrapper class object.
// int num = 10;
// Integer obj = Integer.valueOf(num);

// Unboxing
// Unboxing means converting a wrapper class object back into its corresponding primitive data type.
// Integer obj = Integer.valueOf(20);
// int num = obj.intValue();


// Autoboxing
// Autoboxing means Java automatically converts a primitive value into a wrapper object
// int num = 10;
// Integer obj = num;

// Autounboxing
// Autounboxing means Java automatically converts a wrapper object into a primitive value.
// Integer obj = 20;
// int num = obj;