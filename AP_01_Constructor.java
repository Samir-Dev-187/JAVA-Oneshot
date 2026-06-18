class Student
{
    String name;
    int age;

    public void printInfo()
    {
        System.out.println(this.name);
        System.out.println(this.age);
    }

    // Student() // Non Parameterized Constructor
    // {
    //     System.out.println("Constructor Called!");
    // }

    // Student(String name, int age) // Parameterized Constructor
    // {
    //     this.name = name;
    //     this.age = age;
    // }

    Student(Student s2) // Copy Constructor
    {
        this.name = s2.name;
        this.age = s2.age;
    }
    
    Student()
    {

    }
}


public class AP_01_Constructor 
{
    public static void main(String[] args)    
    {
        // Student s1 = new Student("Samir Shaw", 19);
        // s1.name = "Samir Shaw"; //if we use Parameterized Constructor then we dont need to write this
        // s1.age = 19;
        // s1.printInfo();

        Student s1 = new Student();
        s1.name = "Samir";
        s1.age = 19;

        Student s2 = new Student(s1);
        s2.printInfo();;
    }
}
