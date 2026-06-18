interface Animal
{
    int eyes = 2;
    public void walk();
}

interface Herbivore
{

}

class Horse implements Animal, Herbivore
{
    public void walk()
    {
        System.out.println("walk on 4 legs");
    }
}

public class AP_06_Interfaces 
{
    public static void main(String[] args) 
    {
        Horse h1 = new Horse();
        h1.walk();    
    }
}
