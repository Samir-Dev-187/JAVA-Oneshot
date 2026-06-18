class Student
{
    String name;
    int age;

    Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public void printInfo(String name)
    {
        System.out.println(this.name);
    }

    public void printInfo(int age)
    {
        System.out.println(this.age);
    }

    public void printInfo(String name, int age)
    {
        System.out.println(this.name + " " + this.age);
    } 
}

public class AP_02_Polymorphism 
{
    public static void main()
    {
        Student s1 = new Student("Samir Shaw", 19);

        s1.printInfo(s1.name);
        s1.printInfo(s1.age);
        s1.printInfo(s1.name, s1.age);
    }
}
