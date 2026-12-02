package Encapsulation;
class Student{
    private String name;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}
public class encaps02 {
    
}
// this keyword
// The this keyword refers to the current object.

// this.name	Instance variable of the current object
// name	Local method parameter

// Why do we use this?
// Because it helps distinguish the instance variable from the local parameter.