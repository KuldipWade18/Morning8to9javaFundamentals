package SwitchStatement;

//From JDK 16 onwards, concept of Records has been introduced majorily for the data transfer activities

//Once the object is created, we can change the state of object easily
class MutableClass
{
    private String name;
    private int age;

    public MutableClass(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setAge(int age)

    {
        this.age = age;
    }

    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }
}

//Once the object is created, then we cannot change the data present inside the object
//will not use setter method

class ImMutableClass
{
    private String name;
    private int age;

    public ImMutableClass(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }
}

public class ImmutableAndMutableClass

{
    static void main() {

        MutableClass m1=new MutableClass("Rahim",80);

        System.out.println(m1.getAge());
        System.out.println(m1.getName());

        m1.setAge(20);

        System.out.println(m1.getAge());

        ImMutableClass m2=new ImMutableClass("Sahil",40);







    }
}