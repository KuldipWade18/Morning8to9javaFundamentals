package ExceptionHandaling;

public class Exception_Handling
{
    static void main() {
        //Exception Handling focus only run time error
        //System.out.println(9/0);//ArithmeticException: / by zero
        //System.out.println(0/9);//0

        System.out.println(9.0/0.0);//Infinity--->Exception Occur only int value for other data type it is showing infinity
        System.out.println(9/0.0);//Infinity

        //System.out.println(9.0/0.0);
       // System.out.println(0/0);//ArithmeticException: / by zero-->it is  not a number
       // System.out.println(0.0/0.0);//NaN
      //  System.out.println(0.0/0);//Nan

        //Syntax of try and catch block
        try
        {
            //contain   code that throwing the error

        }
        catch(Exception e)
        {
            //contains a code that handle a error at a runtime
        }

        try
        {

            System.out.println("".charAt(40));//exception is not occur first line then it will move or else throw exception
            System.out.println(10/0);
        }
        catch(ArithmeticException e)//e or anything that we can add inside the code

        {
            System.out.println("please check the mathematical operations");
           // System.out.println(e.getMessage());
        }
        catch(StringIndexOutOfBoundsException e1)
        {
            System.out.println("please check the string index out of bounds");
        }





    }
}
