package SwitchStatement;

/*class Players
{
    private String name;
    private int age;
    private String position;

    public Players(String name, int age, String position)
    {
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }

    public String getPosition()
    {
        return position;
    }

    public String toString()
    {
        return "Players Details are "+name+" - "+age+" - "+position;
        //Players Details are virat - 38 - batsman
    }
}*/

//In order to address the boilerplate code issue for the above immutable class, we will be using the concept of records
//Record --> Special form of a class which promotes immutability
//Records are primarily used for transferring the data from one entity to another entity
//Generates a Canonical Constructor --> Generates a parameterized constructor by default
//Automatically generates the getter methods
//Automatically generates the code for .toString(), .equalsAndHashCode(), .equals()
//Variables are final in nature by default
//Cannot be used in any inheritance concepts

//import java.util.GenericExceptions;
record Players(String name, int age, String position) {

    //Non Canonical Constructors cannot be used ideally, they shall be delegated to canonical constructor
//    public Players(String name)
//    {
//        this(name,0,"");
//    }

    //Compact Constructor which is used for validations during the time of object creation
//    public Players {
//
//        //Here we are validating the data while creating the object
//        if (name.isBlank() && age < 20 && position.isBlank()) {
//            throw new GenericExceptions("Pass valid details while creating the objects");
//        }
//
//
//    }

    public class Records {
        static void main() {
            Players p1 = new Players("virat", 38, "batsman");
            System.out.println(p1);//player[name=virat, age=38, position=batsman]
        }


    }
}