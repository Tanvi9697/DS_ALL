package Assignment1;

import java.rmi.*;

public interface AddServerIntf extends Remote
{
    double add(double a, double b) throws RemoteException;
    double multiply(double a, double b) throws RemoteException;
    double subtract(double a, double b) throws RemoteException;
    double divide(double a, double b) throws RemoteException;
    double power(int b, int p) throws RemoteException;
    int factorial(int n) throws RemoteException;
    int countVowels(String str) throws RemoteException;
    String compare(String s1, String s2) throws RemoteException;
}