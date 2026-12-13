package Static;

public class static01 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        // count is static , all three objects share the same var
        System.out.println(Student.count); // 3
    }
}
// Static Variable (Class Variable)

// That belongs to classs not individual objects
// only one copy of static var is created
// all objects share the same static var
// memory of static var is allocated when the class is loaded

class Student{
    static int count = 0;

    Student(){
        count++;
        System.out.println(count);
    }
}
// access the static var using the class name