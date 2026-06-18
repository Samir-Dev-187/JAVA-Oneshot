class Pen
{
    String color;
    String type;

    public void write()
    {
        System.out.println("Write Something");
    }

    public void printColor()
    {
        System.out.println(this.color);
    }
}

class Student
{
    int age;
    String name;

    public void printInfo()
    {
        System.out.println(this.name);
        System.out.println(this.age);
    }
}

public class AP_00_OOPS
{
    public static void main(String[] args)
    {
        // Pen pen1 = new Pen();
        // pen1.color = "blue";
        // pen1.type = "gel";

        // Pen pen2 = new Pen();
        // pen2.color = "black";
        // pen2.type = "ballpoint";

        // pen1.printColor();
        // pen2.printColor();

        Student s1 = new Student();

        s1.name = "Samir Shaw";
        s1.age = 19;
        s1.printInfo();

    }
}