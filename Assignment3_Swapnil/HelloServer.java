//import HelloApp.*;
//import org.omg.CORBA.*;
//import org.omg.PortableServer.*;
//import org.omg.CosNaming.*;
//
//class HelloImpl extends HelloPOA
//{
//    public String sayHello()
//    {
//        return new StringBuilder("hello guys").reverse().toString();
//    }
//}
//
//public class HelloServer
//{
//    public static void main(String args[])
//    {
//        try {
//            ORB orb = ORB.init(args, null);
//
//            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
//            rootpoa.the_POAManager().activate();
//
//            HelloImpl helloImpl = new HelloImpl();
//            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(helloImpl);
//
//            Hello href = HelloHelper.narrow(ref);
//
//            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
//            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
//
//            NameComponent path[] = ncRef.to_name("Hello");
//            ncRef.rebind(path, href);
//
//            System.out.println("CORBA Server ready...");
//
//            orb.run();
//
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
//}

import HelloApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;

class HelloImpl extends HelloPOA
{
    String SayHello()
    {
        return new StringBuilder("Hello").reverse().toString();
    }
}

public class HelloServer
{
    public static void main(String[] args)
    {
        try
        {
            ORB orb = ORB.init(args, null);
            
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();
            
            HelloImpl helloImpl = new HelloImpl();
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(helloImpl);

            Hello href = HelloHelper.narrow(ref);
            
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            
            NameComponent path[] = ncRef.to_name("Hello");
            ncRef.rebind(path, href);
            System.out.println("CORBA Server ready...");
            
        }
        catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}