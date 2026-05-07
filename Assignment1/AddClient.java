package Assignment1;

import java.rmi.*;

public class AddClient
{
    public static void main(String args[])
    {
        try {
            String url = "rmi://localhost/AddServer";

            AddServerIntf obj = (AddServerIntf) Naming.lookup(url);

            System.out.println("Add: " + obj.add(5, 3));
            System.out.println("Subtract: " + obj.subtract(10, 5));
            System.out.println("Multiply: " + obj.multiply(5, 3));
            System.out.println("Divide: " + obj.divide(15, 3));
            System.out.println("Power: " + obj.power(15, 3));
            System.out.println("Factorial: " + obj.factorial(5));
            System.out.println("Vowels: " + obj.countVowels("hello"));
            System.out.println("Compare: " + obj.compare("apple", "banana"));
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}