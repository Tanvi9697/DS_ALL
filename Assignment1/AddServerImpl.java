package Assignment1;

import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class AddServerImpl extends UnicastRemoteObject implements AddServerIntf
{
    public AddServerImpl() throws RemoteException
    {
        super();
    }
    public double add(double a, double b) throws RemoteException
    {
        return a + b;
    }
    public double multiply(double a, double b)
    {
        return a * b;
    }
    public double subtract(double a, double b)
    {
        return a - b;
    }
    public double divide(double a, double b)
    {
        return a / b;
    }
    public double power(int b, int p)
    {
        return Math.pow(b, p);
    }
    public int factorial(int n)
    {
        int fact = 1;
        for(int i=1; i<=n; i++)
        {
            fact *= i;
        }
        return fact;
    }
    public int countVowels(String str)
    {
        int count = 0;
        for(char ch: str.toLowerCase().toCharArray())
        {
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            {
                count++;
            }
        }
        return count;
    }
    public String compare(String s1, String s2)
    {
        return (s1.compareTo(s2) > 0) ? s1 : s2;
    }
}