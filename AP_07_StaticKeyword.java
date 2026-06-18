class Student
{
    String name;
    static String school;
}


public class AP_07_StaticKeyword 
{
    public static void main(String[] args) 
    {
        Student.school = "NNV";

        Student s1 = new Student();
        s1.name = "Samir Shaw";
        System.out.println(s1.name + " " + s1.school);
    }
}
