package var_argsconcepts;

public class VarAargsConcept
{
    static void main() {
     sumOfNumbers(10,20,30,40,50);
    }
// var-args when method can accept zero and more args

    public static void sumOfNumbers(int a,int b,int c)
    {
        System.out.println(a+b+c);
    }

    //this method can accept one and more arguments
    //... 3 dots represent the var-arg
    //only one varargs used
    public static void sumOfNumbers(int ...a)
    {
        //int ...a---> VarArgs will return the Integer array
        int sum=0;

        for(int i=0;i<a.length;i++)
        {
            sum+=a[i];
        }
        System.out.println(sum);

    }

    //it is not accepting the value
  /*  public static void sumOfNumbers(int ...a,double b)
    {
        //int ...a---> VarArgs will return the Integer array
        int sum=0;

        for(int i=0;i<a.length;i++)
        {
            sum+=a[i];
        }
        System.out.println(sum);*/

    //var args shall be the last argument inside the method
    public  static void sumOfNumbers(String a,int...b)
    {

    }

    }

