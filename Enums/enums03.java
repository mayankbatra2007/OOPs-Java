package Enums;

public class enums03 {
    public static void main(String[] args) {
        Direction d = Direction.NORTH;
        // Before override
        System.out.println(d.toString()); // NORTH

        Direction[] drxns = Direction.values();
        for(Direction drxn : drxns){
            System.out.println(drxn);
        }

        System.out.println(Direction.NORTH.ordinal());
        System.out.println(Direction.SOUTH.ordinal());
    }
}
enum Direction {
    NORTH, SOUTH, EAST, WEST;
    @Override
    public String toString(){
        return "Direction " + name(); // Direction: NORTH
    }
}
// toString() -> method returns the string representation of an enum constant

// values() -> method returns an array containing all enum constants in their declaration order.
// return array
// contains all enums constans
// order is same as declaraton order

// ordinal() -> method returns the position (index) of an enum constant