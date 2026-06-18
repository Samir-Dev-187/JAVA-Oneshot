package bank;

public class Bank 
{
    public static void main(String[] args)    
    {
        Account ac1 = new Account();
        ac1.name = "Samir Shaw";
        ac1.gmail = "samirshaw@gmail.com";

        // ac1.password = "abcd" // not possible to access password because its private
        ac1.setPassword("Samir@123");
        System.out.println(ac1.getPassword());
    }
}
