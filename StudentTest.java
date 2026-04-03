public class StudentTest
{
    public static void main(String[] args)
    {
        // Creating OBJECTS from the Student class

        // Object 1
        Student student1 = new Student();
        student1.name = "Malachi";
        student1.age = 25;

        // Object 2
        Student student2 = new Student();
        student2.name = "John";
        student2.age = 22;

        // Calling methods on objects
        student1.displayInfo();
        student2.displayInfo();

        // Explanation:
        // Student is the CLASS (blueprint)
        // student1 and student2 are OBJECTS (instances)
    }
}