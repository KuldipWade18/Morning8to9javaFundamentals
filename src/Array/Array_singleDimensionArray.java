package Array;

import java.util.Arrays;

public class Array_singleDimensionArray
{
    static void main()
    {
        //Array-->
       // array is collection of elements of same data

       int [] a1=new int [10];//size is 10
//        System.out.println(a1.length);//10-->Array index always start from Zero
//        System.out.println(a1);//[I@27716f4-->I Stands for integer array Memory address
//        System.out.println(Arrays.toString(a1));//[0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
//        //By default integer value is zero

        Arrays.fill(a1,50);//it is filling Zero to 50 value for all
        System.out.println(a1);//[I@27716f4-->Memory Address
        System.out.println(Arrays.toString(a1));
        //copy array a1 into another array whse size is 10
        int []b1=Arrays.copyOf(a1,15);//size is 15

        System.out.println(Arrays.toString(b1));//[50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 0, 0, 0, 0, 0]
        //upto 10 it is copy then agin it is filling the default value
        Arrays.fill(b1,10,15,100);
        System.out.println(Arrays.toString(b1));//[50, 50, 50, 50, 50, 50, 50, 50, 50, 50, 100, 100, 100, 100, 100]


    }
}
