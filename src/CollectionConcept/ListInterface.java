package CollectionConcept;

import java.util.ArrayList;
import java.util.List;

public class ListInterface
{
    //List:
    //1. It is an interface
    //2. It allows duplicate values
    //3. It stores the data as per the insertion order (FIFO Model)
    //4. It allows null values
    //5. It is being implemented in ArrayList, LinkedList, Vector, Stack
    //6. Dynamic size of collection

    //Syntax of creating a list:
    //List listName=new ArrayList();

    //Please follow the rules of declaring the variable while working with arraylist

    static void main()
    {
        //Behind the scenes, Arraylist follows a "dynamic array" data structure
        //Initially when we create list, the capacity of the list is 10
        //Once the size of the list exceeds 10, then it will automatically increase the capacity of the list by 1.5 times ==> 1.5*10 = 15
        List l1=new ArrayList();
        l1.add("Hello");;
        l1.add(false);
        l1.add(400);
        l1.add(-500);
        l1.add(509.24);
        l1.add(-9012.4);
        l1.add("Hello");
        l1.add(null);
        l1.add('5');
        l1.add(null);

        //Behind the scenes while printing the list, it will override the .toString() method and data will be stored
        //in the form of StringBuilder
        System.out.println(l1);
        // [Hello, false, 400, -500, 509.24, -9012.4, Hello, null, 5, null]

        System.out.println(l1.size()); // 10
        System.out.println(l1.contains(null)); // true
        //Checks if the given list is empty or not
        //Returns true if the above condition is satisfied else false
//        System.out.println(l1.isEmpty());

        //Prints the first value that is present in the list
        //  System.out.println(l1.getFirst()); //JDK 21 Function which is coming from SequencedCollection Interface

       //Prints the last value that is present in the list
//        System.out.println(l1.getLast()); //JDK 21 Function which is coming from SequencedCollection Interface
//        System.out.println(l1);

        //Prints the value that is present at the 4th index position
//        System.out.println(l1.get(4));
//        System.out.println(l1.get(8));

        //Throws IndexOutOfBounds Exception as we are trying to access the list which is beyond the size of the list
        try {
            System.out.println(l1.get(100));
        }

        catch (IndexOutOfBoundsException e1)
        {
            System.out.println("Please check the size of the list before performing the operations");
        }


        //change the value
        //Replacing the value that is present at the 6th index position
        l1.set(6,9002.52);

        System.out.println(l1);

        //Adding the value at the start of the list
        l1.addFirst("Worlds"); //JDK 21 Function coming from the SequencedCollection Interface

        //Adding the value at the end of the list
        l1.addLast("Data Worlds"); //JDK 21 Function coming from the SequencedCollection Interface

        System.out.println(l1);

        //Removing the value at the start of the list
        l1.removeFirst(); //JDK 21 Function coming from the SequencedCollection Interface

        //Removing the value at the end of the list
        l1.removeLast(); //JDK 21 Function coming from the SequencedCollection Interface

        System.out.println(l1);

        //Other vlaues will be shifted to the right by 1 index position
        l1.add(5,"Hello");

        System.out.println(l1);

        //Removes the value that is present at 3rd index position
        l1.remove(3);

        System.out.println(l1);

        //Reverses the list as per the insertion order
        System.out.println(l1.reversed()); //JDK 21 Function from Sequenced Collection Interface

        //l1.clear(); //Erases the complete data from the list

        //System.out.println(l1.size());

        //Prints the index postion of the first occurence of the word "Hello" in the given list
        System.out.println(l1.indexOf("Hello"));

        //Prints the index postion of the last occurence of the word "Hello" in the given list
        System.out.println(l1.lastIndexOf("Hello"));

        //.removeIf will accept a Predicate Interface where it accepts one value and returns a boolean value
        //Predicate interface is majorily used to filter out the data
        //.removeIf() function accepts a Lambda Expression
        l1.removeIf(s-> s instanceof Double);

        System.out.println(l1);


    }
}
