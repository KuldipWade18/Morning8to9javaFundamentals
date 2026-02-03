package ExceptionHandaling;

public class StackOverFlowError
{
    //stack-->last in first out
    public static void main(String[] args)
    {
        try
        {
            firstmethod();
        }
        catch (Throwable e)
        {
            e.printStackTrace();
        }

    }
static void firstmethod()
{
    System.out.println("firstmethod called");//ExceptionHandaling.StackOverFlowError
    secondmethod();
}
static void secondmethod()
{
    System.out.println("secondmethod called");//ExceptionHandaling.StackOverFlowError
    firstmethod();
}
}
