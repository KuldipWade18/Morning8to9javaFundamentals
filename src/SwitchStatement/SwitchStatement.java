package SwitchStatement;



public class SwitchStatement
{
public static void main(String args[])
{
  //it was introduced in jdk 1.2

    //Syntax of switch case:
    /**switch(expression)
     {
     case 1: //Block of code to be executed
     break;
     case 2: //Block of code to be executed
     break;
     default: //Block of code to be executed
     }**/

    int b=45;
    switch (b)
    {
        case 1:
            System.out.println("Value is 10");
            break;
        case 2:
            System.out.println("Value is 20");
            break;
        case 3:
            System.out.println("Value is 30");
            break;
        default:
            System.out.println("Value is not match ");
    }
            //from jdk 2.5 onwards switch started enum

                switch(SampleEnum.Monday) {
                    case Monday:
                        System.out.println("Value is :" + SampleEnum.Monday.getDay());
                        break;
                    case Tuesday:
                        System.out.println("Value is Tuesday");
                        break;

                    case Wednesday:
                        System.out.println("Value is Wednesday");
                        break;

                    //default value is not required b/c we directly pass the value monday


                }
                //from jdk 1.7 onwards switch started supporting the concept of string

               String s2="Kuldip is learning the java concept";

    switch (s2)

        {
        case "Kuldip":
            System.out.println("kuldip is learning the java concept");
            break;

            case "learning":
                System.out.println("learning the java concept");
                break;

                case "switch concept with string":
                    System.out.println("switch concept with string");
                    break;

                    default:
                    System.out.println("string value is not match");


        }

        //*****switch Expression*******//

    //From JDK 12 onwards, we have the concept of using switch expressions:
    //When we are using the switch expression, break statement need be written explicitly, it is automatically included

    int k=500;

    switch (k)
    {
        case 100 -> System.out.println("Value is 100");
        case 200 ->  System.out.println("Value is 200");
        case 300 ->  System.out.println("Value is 300");
        case 400 ->  System.out.println("Value is 400");
        case 500 ->  System.out.println("Value is 500");
        default -> System.out.println("Invalid value");
    }


    SampleEnum Tuesday=SampleEnum.Tuesday;
    switch (Tuesday)
    {
        case Monday -> System.out.println("Monday is called");
        case Tuesday -> System.out.println("Tuesday is called");
        case Wednesday -> System.out.println("Wednesday is called");
        case Thursday -> System.out.println("Thursday is called");

        default ->  System.out.println("Invalid value");
    }

    //From JDK 14 onwards, switch expressions started supported string values
    String s6="Learning Switch Case";

    switch (s6)
    {
        case "Learning" -> System.out.println("Learning");
        case "Switch" -> System.out.println("Switch");
        case "Cases" -> System.out.println("Cases");
        case "Learning Switch Cases" -> System.out.println("Learning Switch Cases");

        default ->  System.out.println("Invalid value");
    }
    //From JDK 15 onwards, switch started supporting multiple cases within a single case
    int l=500;

    switch (l)
    {
        case 100,200,300,400,500 -> System.out.println("Value is less than 500");
        case 600,700,800,900,1000 -> System.out.println("Value is between 600 and 1000");
        default -> System.out.println("None of the above scenarios are matching");
    }

    String o1="Learning Swtich statements";

    switch (o1)
    {
        case "Switch", "Swtich Statements","Learning Swtich Statements" -> System.out.println("Condition Satisfied");
        case "Statements" -> System.out.println("Statements data found");

        default -> System.out.println("None of the above conditions are satisfied");
    }


//        var o="Samples";
//
//        switch (o)
//        {
//            case "Hello" -> System.out.println("String Value Encountered");
//        }


    String o2="Learning Swtich statements";

    switch (o2)
    {
        case "Switch", "Swtich Statements","Learning Swtich Statements" -> System.out.println("Condition Satisfied");
        case "Statements" -> System.out.println("Statements data found");

        default -> System.out.println("None of the above conditions are satisfied");
    }


    //In JDK 17 onwards, switch started introducing the concept of pattern matching
    Object o10="Samples Data";

    switch (o10)
    {
        case Integer i -> System.out.println("Value is integer: "+i);
        case Double d -> System.out.println("Value is double: "+d);
        case Float f -> System.out.println("Value is float: "+f);
        case String s -> System.out.println("Value is string: "+s);
        default -> System.out.println("Invalid value");
    }

    //** SWITCH DOES NOT SUPPORT BOOLEAN AND DOUBLE VALUES as the SWITCH EXPRESSIONS

    //From JDK 24 onwards, switch started supported primitive data types
    switch (o10)
    {
        case int i -> System.out.println("Value is integer: "+i);
        case float f -> System.out.println("Value is float: "+f);
        case double d -> System.out.println("Value is double: "+d);
        case String s -> System.out.println("Value is string: "+s);
        default -> System.out.println("Invalid value");
    }

    //Guarded Patterns:

    int age=10;

    switch (age)
    {
        case int i when age>=18 -> System.out.println("Eligible to Vote");
        case int j when age<18 -> System.out.println("Not Eligible to Vote");
        default -> System.out.println("Invalid value");
    }




}
}
