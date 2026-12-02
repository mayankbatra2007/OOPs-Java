package Packages;

import Packages.mypack.Student;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.display();

    }
}
// Student belongs to mypack.
// We import it using import mypack.Student.
// We create its object.
// We call its display() method.