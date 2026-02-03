package CollectionConcept;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class Set1
{
	public static void main(String[] args)
	{
        //Set:
        //1. It is an interface
        //2. It does not allow duplicate values
        //3. It does allow null values
        //4. Data insertion is not preserved and the data is stored in a random order
        //(Data is stored in a set based on the hashing algorithm)
        //5.It is implemented in HashSet, LinkedHashSet, TreeSet

        //Syntax of creating a set:
        //Set setName=new HashSet();

        //Default capacity of a set is 16
        //as soon as the capacity reaches to full, then it will double the capacity of the set
        //We have a concept called as "Loading Factor" which will determine when to double the capacity of the set
        //By Default the loading factor is 0.75
        Set s2=new HashSet();
        s2.add(false);
        s2.add(500);
        s2.add(false);
        s2.add("Sample Data");
        s2.add(null);
        s2.add('r');
        s2.add(42.235);

        System.out.println(s2); // [null, r, 500, false, Sample Data, 42.235]

        System.out.println(s2.size());
        System.out.println(s2.isEmpty());

        System.out.println(s2.contains('e'));
        System.out.println(s2.contains(42.235));
        System.out.println(s2);  //[null, r, 500, false, Sample Data, 42.235]--if suppose we add new value then it will change
        System.out.println(s2.remove(null));

        System.out.println(s2);

        //s2.clear();

        System.out.println(s2.isEmpty());


        //Unmodifable Set which is coming from Unmodifiable Collections
        //We cannot use null values inside an unmodifiable collection else it will throw NullPointer Exception
        //Duplicate values are not allowed inside unmodifiable set else it will throw IllegalArgumentException
        Set s3=Set.of(400,200.24,56.3,"King");

        System.out.println(s3);

        //Combines the data that is present in s2 and s3 and stores it in s2
        //Union Operation
        s2.addAll(s3);

        System.out.println(s2);

        //Retains all the common values between s2 and s3 and stores it in s2
        //Intersection Operation
        s2.retainAll(s3);   //Set s3=Set.of(400,200.24,56.3,"King");
        //[400, King, 200.24, 56.3]

        System.out.println(s2);

        //Removing all the values of s3 that is present in s2
        //Difference Operation
        s2.removeAll(s3);

        System.out.println(s2);

        //We are creating a by providing the default capacity of what the end user wants
        //and the load factor
        Set s5=new HashSet(20,0.9f);

        for(int i=0;i<20;i++)

            s5.add(ThreadLocalRandom.current().nextDouble());

        System.out.println(s5);

    }
}
