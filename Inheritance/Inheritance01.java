package Inheritance;

public class Inheritance01 {
    
}
// Inheritance is an OOP concept in which one class acquires the properties (variables) and behaviours (methods) of another class.
// A child class can use the properties and methods of its parent class without rewriting the code.

// Think about a university:
// - Parent class: Person
// - Child class: Student
// - Child class: Teacher

// Both students and teachers have common properties like name and age.
// Instead of writing the same code in both classes, we create a parent class called Person.


class Parent{
    // variables and methods
}
class Child extends Parent{
    // additional vars and methods
}

// extends is the keyword used for inheritance.
// Parent is the superclass (parent class).
// Child is the subclass (child class).