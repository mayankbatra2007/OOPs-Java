package Enums;

public class enums02 {
    public static void main(String[] args) {
        
    }
}
// Internal working of Enum
// enum Day {
//     MONDAY,
//     TUESDAY,
//     WEDNESDAY
// }

// Internally

// final class Day extends Enum<Day> {
//     public static final Day MONDAY = ...;
//     public static final Day TUESDAY = ...;
//     public static final Day WEDNESDAY = ...;
// }

// IMP**
// 1. Enum extends java.lang.Enum
// Every enum automatically extends the built-in Enum class.
// 2. Constants are objects
// Each enum constant is an object of that enum type
// 3. Enum cannot extend another class
// Java does not support multiple inheritance of classes.
// Since enum already extends java.lang.Enum, it cannot extend another class
// 4. Enum constructors
// Enum constructors cannot be public or protected. They are private or package-private