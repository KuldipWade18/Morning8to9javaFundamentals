package CollectionConcept;

import java.util.Iterator;
import java.util.List;

public class IteratingAcrossLists
{
    static void main() {
        List l4= List.of("Samples","Information","of","Data",true,false);

        //1st way:
        //Using the for loop:

//        for(int i=0;i<l4.size();i++)
//        {
//            System.out.println(l4.get(i));
//        }

        System.out.println("**************************************************************************");

        //2nd Way:
        //Using the iterator:

        //.iterator moves only in forward direction
        Iterator i3=l4.iterator();

        while (i3.hasNext())
        {
            System.out.println(i3.next());
        }

        System.out.println("**************************************************************************");

        //3rd Way:
        //For Each loop is a wrapper around the iterator and introduced since JDK 8 onwards

        //We are reading individual values from the given list of values
        for(Object o1:l4)
        {
            System.out.println(o1);
        }
    }
}



