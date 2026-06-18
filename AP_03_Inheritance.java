class Shape
{
    String color;
}

class Triangle extends Shape // Single Level Inheritance
{
    public void area(int l, int h)
    {
        System.out.println(1/2*l*h);
    }
}

class Circle extends Shape // Hirarcial Inheritance
{
    public void area(int r)
    {
        System.out.println(3.14*r*r);
    }
}

class EquilateralTriengle extends Triangle // Multi Level Inheritance
{
    public void area(int l, int h)
    {
        System.out.println(1/2*l*h);
    }
}

public class AP_03_Inheritance 
{
    public static void main(String[] args)    
    {
        // Triangle t1 = new Triangle();
        // t1.color = "Red";
    }
}
