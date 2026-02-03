package StreamsConcept;

import java.util.List;
import java.util.function.Predicate;

public class Streamconcepts
{
    static void main() {

        List<Integer> l2= List.of(1, 2, 3, 4, 5);

        //1. .forEach method:--->Consumer Functional Interface
        //.forEach is used to process the information present inside the collection
        //.forEach uses Consumer Functional Interface --> Accepts one argument and returns void
        //.forEach method is a terminal operation

        //1. Terminal Operation --> After the operation is performed on the given set of data, we cannot continue for further operations

        l2.forEach(s-> System.out.println(s)); //1,2,3,4,5

        System.out.println("*******************************************************************************************************");

        //In Streams we have two different types of operations:
        //1. Terminal Operation --> After the operation is performed on the given set of data, we cannot continue for further operations
        //2. Intermediate Operation --> After the operations is performed on the given set of data, we can still continue the operations on the remaining set of data

        //Manual testing era--->upto 2014
        //automation testing--->upto 2025
        //cognative testing era--->2025

        // 2. Intermediate Operation

        //2. .filter method:--->Predicate Functional Interface
        //.filter is used to filter the data as per the end user requirements
        //.filter uses Predicate Functional Interface --> Accepts one argument and returns boolean
        //Predicate means we check whether the condition is satisfied for the given set of data
        //.filter is an intermediate operation --> Once the data is filtered, on the filtered set of data we can still continue our operations


        //2. Intermediate Operation --> After the operations is performed on the given set of data, we can still continue the operations on the remaining set of data
        l2.stream().filter(s-> s%2==0); //Streams are lazy in nature:
        ///l2.stream() --> Converted into a stream of data

        //Streams are lazy in nature:
        //1. If there is no terminal operation, then the intermediate operations will not be executed
        l2.stream().filter(s-> s%2==0).forEach(s-> System.out.println(s));

        System.out.println("*******************************************************************************************************");

        //3. .map method:--->Functional Interface
        //.map is a method that is used to transform the data from one form to another form
        //.map uses Function Functional Interface --> Accepts one argument and returns the value of the desired choice
        //Function interface is used for transforming the data from one form to another form
        //.map is an intermediate operation --> Once the data is transformed, on the given set of data we can still continue our operations

        l2.stream().map(s-> s*2).forEach(s-> System.out.println(s));

        System.out.println("*******************************************************************************************************");


        //4. Using multiple predicates in filter concept

        List<Double> l1= List.of(50.23,23532.235,2235.235,9325.3684,892.3254);

        Predicate<Double> p1= s->s%3==0;
        Predicate<Double> p2=s->s%7==0;

        Predicate<Double> combined=p1.and(p2);

        l1.stream().filter(combined).forEach(s-> System.out.println(s));
        //it is lazy if coition is nt satisfie then it will not return the value

        System.out.println("*************************************************************************************************************************************");

        //5. Limit : Restricting the stream to display only a certain amount of Information
        //.limit is an intermediate operation

        List<String> names=List.of("Harry","Sammy","Badree","Head","Maddinsion","Smith");

        //Displaying the first two records
        //names.stream().limit(2).forEach(s-> System.out.println(s));
         names.stream().limit(4).forEach(s-> System.out.println(s));

        System.out.println("*************************************************************************************************************************************");

        System.out.println("*************************************************************************************************************************************");

        //6. Skip: Skips/ignores certain set of values
        //.skip is an intermediate operation

        //Skips/Ignores first two values and prints the remaining set of records
        names.stream().skip(2).forEach(s-> System.out.println(s));

        System.out.println("*************************************************************************************************************************************");


        //7. .count --> Prints the total number of values present in the given collection
        //Count is a terminal operation

        System.out.println(names.stream().count());

        System.out.println("*************************************************************************************************************************************");

        //Use the combination of limit, skip, count
        System.out.println(names.stream().limit(3).skip(1).count());

        System.out.println("*************************************************************************************************************************************");
        //8. .sorted() --> Sorts the data in the ascending order
        //.sorted is an intermediate operation

        names.stream().sorted().forEach(s-> System.out.println(s));

        System.out.println("*************************************************************************************************************************************");

        //9. .allMatch --> Checks whether the given condition is satisfied for all the given set of data
        //.allMatch is a terminal operation which returns a boolean value

        //Checking whether the length of the string is greater than 5 for all the strings
        //Returns true if the above condition is satisfied for all the strings else false
        System.out.println(names.stream().allMatch(s-> s.length()>3)); //true
        System.out.println(names.stream().allMatch(s-> s.length()<=3));//false

        System.out.println("*************************************************************************************************************************************");

        //10. .noneMatch --> Checks whether the given condition is not satisfied for all the given set of data
        //.noneMatch is a terminal operation which returns a boolean value

        //Checking whether the length of the string is greater than 10 for all the strings --> This condition shall not be satisfied for any of the strings
        //Returns true if the above condition is not satisfied for all the strings else false
        System.out.println(names.stream().noneMatch(s-> s.length()>10));  //true

        System.out.println("*************************************************************************************************************************************");

        //11. anyMatch --> Checks whether the given condition is satisfied for atleast for one set of data
        //.anyMatch is a terminal operation which returns a boolean value

        //Checking whether the length of the string is greater than 7 for any of the strings
        //Returns true if the above condition is satisfied else false
        System.out.println(names.stream().noneMatch(s-> s.length()>7));

        System.out.println("***************************************************************************");
    }
}
