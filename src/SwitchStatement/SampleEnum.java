package SwitchStatement;

    //from jdk 2.5 onwards switch started enum
    //---> it is collection of constant value
    //it is special class which is a collection of constant value


public enum SampleEnum
{
    //every constant value inside the enum  is an object

    //public static final Monday=new SampleEnum("Monday");--->by default JVM Created
    Monday("Monday"),
    //public static final Tuesday=new SampleEnum();-->without parameterised constructor
    Tuesday("Tuesday"),
    Wednesday("Wednesday"),
    Thursday("Thursday"),
    Friday("Friday"),
    Saturday("Saturday"),
    Sunday("Sunday");

    private String day;
    private SampleEnum(String day)//by default constructor should be private or default it should be
    {
        this.day=day;

    }

    public String getDay()
    {
        return day;
    }
}
