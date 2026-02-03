package CollectionConcept;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class listpart2
{
    public static void main(String args[])
    {
        //These kind of lists are known as Unmodifiable Lists
        //It has been derived from the concept of Unmodifiable Collections in JDK 9 Onwards
        List l2=List.of(40,20,400,120.325);

        //When we say a collection is not modifiable meaning, no one cannot change the data
        System.out.println(l2);
        //Below line of code throws Unsupported Operation error as it is not allowed to perform the operations
        //    l2.add("Hello"); // UnsupportedOperationException

        List l3=new ArrayList(l2);
        System.out.println(l3);//[40, 20, 400, 120.325]
        l3.add(200.42);
        l3.add(400.42);
        System.out.println(l3);  //[40, 20, 400, 120.325, 200.42, 400.42]

        List l4=new ArrayList(l2);

        l4.add("Hello World");
        l4.add("New Data");
        l4.add("Sample Operations");

        System.out.println(l4); //l4-->[40, 20, 400, 120.325, Hello World, New Data, Sample Operations]


        //Combines the data that is present in l3 and l4 and stores it in l3
        //Union Operation
        l3.addAll(l4); // [40, 20, 400, 120.325, 200.42, 400.42, 40, 20, 400, 120.325, Hello World, New Data, Sample Operations]

        System.out.println(l3);

        //Retains the common data that is present between l3 and l4 and stores it in l3
        //Intersection Operation
        l3.retainAll(l4);

        System.out.println(l3); // [40, 20, 400, 120.325, 40, 20, 400, 120.325, Hello World, New Data, Sample Operations]

        //Removes all the values of l4 that is present in l3 and stores it in l3
        //Difference Operation
        l3.removeAll(l4);

        System.out.println(l3);

        System.out.println(l3.isEmpty());
        //Erases the complete data from the list
        l4.clear();

        System.out.println(l3.size()==l4.size());




        //Arrays.asList function is used to convert the arrays to the list
        List l5= Arrays.asList(40,20,400,300,200,true);

        System.out.println(l5);  // [40, 20, 400, 300, 200, true]

        //We cannot add more elements than the given size
        //Whenever we are using the function that is Arrays.asList --> Size of the data will be fixed. it cannot be increased
        //In this case, it throws UnSupportedOperationException as this is not allowed
//        l5.addLast(5000);   //UnsupportedOperationException

        //Removing the value present at 3rd index position
        //Removal of data is also not allowed whenever we are using arrays.asList
        //  l5.remove(3);

        //We can modify the existing set of data, when we are using Arrays.asList function
        l5.set(2,600);
        System.out.println(l5);  //[40, 20, 600, 300, 200, true]

        List l6=new ArrayList(l5);

        l6.add("Samples");
        l6.add("Owners");

        System.out.println(l6);
        //Extracts the data from the list that is present at 2nd index position till 4th index position
        //Here it is not extracting the data and putting it another list.
        //We are creating a view of the list from 2nd index position till 4th index position
        List l7=l6.subList(2,4);

        System.out.println(l7);

        l6.add(3,"604");

        System.out.println(l6);
        System.out.println(l7); //Throws Concurrent Modification Exception, we are trying to perform different operations on a list simulteanously
    }
}
