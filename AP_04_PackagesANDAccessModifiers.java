import bank.*;

public class AP_04_PackagesANDAccessModifiers
{
    public static void main(String[] args)    
    {
        Account ac1 = new Account();
        ac1.name = "Customer 1";
        
        System.out.println(ac1.name);
    }
}
