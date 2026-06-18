abstract class Animal
{
    abstract void walk();
    public void eat()
    {
        System.out.println("Animal Eats");
    }

    Animal()
    {
        System.out.println("You are creating a new Animal");
    }
}

class Horse extends Animal
{
    public void walk()
    {
        System.out.println("Walks on 4 legs");
    }

    Horse()
    {
        System.out.println("You are creating a Horse");
    }
}

class Chicken extends Animal
{
    public void walk()
    {
        System.out.println("Walk on 2 legs");
    }
}

public class AP_05_Absturction 
{
    public static void main(String[] args)    
    {
        Horse h1 = new Horse();
        // h1.walk();
        // h1.eat();
    }
}
