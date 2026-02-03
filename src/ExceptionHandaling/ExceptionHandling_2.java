package ExceptionHandaling;

public class ExceptionHandling_2
{
    static void main()
    {
        try
        {
            System.out.println(10/0);
            String s3="999.99";//it is double value and we convert into int value

            System.out.println(Integer.parseInt(s3));//NumberFormatException
            String s2=null;
           // System.out.println(s2.length());//NullPointerException
            System.out.println(s2.charAt(3));//NullPointerException

        }

        catch(NullPointerException e)
        {
            System.out.println("Please enter a valid string point");
        }
        catch(NumberFormatException e)
        {
            System.out.println("Please enter a valid number");
        }
        //Exception is the parent class of all kinds of exceptions in JAVA
        catch(Exception e)
        {
           // System.out.println(e);
            // Prints the complete log of the execution that has occured

            //Prints the message of the exception occured
            System.out.println(e.getMessage());
            /// by zero
           // e.printStackTrace();

            //"C:\Users\kuldip wade\.jdks\openjdk-25.0.1\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2024.3.1.1\lib\idea_rt.jar=58898" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath "C:\Users\kuldip wade\IdeaProjects\Java_Basic_RahulSir\out\production\Java_Basic_RahulSir" ExceptionHandaling.ExceptionHandling_2
            //java.lang.ArithmeticException: / by zero
            //	at ExceptionHandaling.ExceptionHandling_2.main(ExceptionHandling_2.java:9)
        }

        finally
        {
            //This block will always be executed irrespective of what happens between try/catch block
            //Use Cases:
            //1. Closing the DB Connections
            //2. Closing the Open File Object so as to prevent the file deadlocks
            //3. Closing the resources
            System.out.println("This is a finally block");
        }
    }
}
