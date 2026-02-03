package ExceptionHandaling;

public class orconditionexception
{
    public static void main(String[] args)
    {
        try
        {
            System.out.println(new int[]{4,5,6}[10]);
            System.out.println(9/0);
        }
        //we can manage multiple exception with the help or condition--->
        catch (ArithmeticException | NullPointerException e1)
        {
            System.out.println("please resolve the issue");
        }
        catch (ArrayIndexOutOfBoundsException e1)
        {

            //RunTimeException is the parent class for all the exceptions that occur during the time of executions
            //Custom Exception message using the throw keyword
       //  throw  new RuntimeException("Please check the size of the array before  trying");
            throw  new GenericException("Please check the size of the array before  trying");

        }
        catch (Throwable e)//--->always in last to handle
        {
            e.printStackTrace();
        }

    }
}
