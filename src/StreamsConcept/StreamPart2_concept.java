package StreamsConcept;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Employee(String name, String designation, double salary)
{


}
public class StreamPart2_concept
{
    static void main()
    {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Kuldip","Dev",10003294));
        employees.add(new Employee("Geetha","HR",902497));
        employees.add(new Employee("Archana","QA Engineer",982345.20));
        employees.add(new Employee("Basalingappa","Devops",99824775.5));

        System.out.println(employees);
        // employees.stream().sorted().forEach(s->System.out.println(s)); // ClassCastException

        //Why it throws an error, because it does not know how to sort the data
        //We use the concept of comparator interface to provide the required sorting algorithm
        //Comparator is a functional interface which accepts two arguments and returns an integer value

        //compare by using the name
        Comparator<Employee>c1=(e1,e2)->e1.name().compareTo(e2.name());
        employees.stream().sorted(c1).forEach(s->System.out.println(s));
        System.out.println("**********************************************************************************************");
        //compare by using the salary
        //Assening order of salary
        // 1.Comparator<Employee> c2=(e1,e2) -> Double.compare(e2.salary(),e1.salary());

        //2.descending order of salary
        Comparator<Employee> c2=(e1,e2) -> Double.compare(e1.salary(),e2.salary());

        //3.base on second character sorting
        Comparator<Employee> c3=(e1,e2) -> Character.compare(e2.name().charAt(2),e1.name().charAt(2));

        //employees.stream().sorted(c3).forEach(s->System.out.println(s));

        employees.stream().sorted(c1.thenComparing(c2).thenComparing(c3)).forEach(s-> System.out.println(s));

        System.out.println("**********************************************************************************************");



    }

}
