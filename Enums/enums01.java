package Enums;

public class enums01 {
    public static void main(String[] args) {
        
    }
}
// Enum
// Enum (Enumeration) is a special type of class in Java that represents a fixed set of constants

// for example:
// - Days of the week, - Order status, - Payment status

// without enum
// String day = 'Monday';
// someone can write String day = "Mondey";
// not give error

// enum Day {
//     MONDAY,
//     TUESDAY,
//     WEDNESDAY,
//     THURSDAY,
//     FRIDAY,
//     SATURDAY,
//     SUNDAY
// }

// Day today = Day.MONDAY;
// Day is enum and Monday is one of its constants

// IMP**
// special class
// Enums constants are implicitly public, static, final
// Enums fixed set of values
// we can not create object of enum using new
// enums constants are type safe