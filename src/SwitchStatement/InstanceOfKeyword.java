package SwitchStatement;

public class InstanceOfKeyword
{
    public static void main(String[] args)
    {
        Object ob=new String("Samples");
        System.out.println(ob);//Samples

        ob=new Integer(200);
        System.out.println(ob);
        //IN JDK 16 java team introduced the keyword that is instanceOf to check if the given object is a child of certain object

        //We are checking whether the o1 is storing the Integer Object reference
        //Returns true if the above condition is satisfied else false
        System.out.println(ob instanceof Integer);//true--->instanceof--->to check what types of object store

        System.out.println(ob instanceof String);//false
    }
}
