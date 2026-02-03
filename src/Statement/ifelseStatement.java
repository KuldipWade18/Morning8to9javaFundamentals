// not required the package -->class-->mainMethod--->
     void main()
    {
        char c5='t';

        if(c5!=132)
        {
            //System.out.println("the value is " +c5+ " +is not matching");
            System.out.printf("the value is not matching  %c ",c5);
            //%c --->Character %s--->String %d---->Integer,short,byte //.2f-->flot decimal value having 2 decimal value
            //%b-->boolean
        }
        else
        {
            System.out.println("the value is " +c5+ " +is matching");
        }

        int a=10;
        double d=500;
        char c6='k';
        boolean b=true;
        System.out.printf("integer value %d and the double value is %.2f and the character value is %c and the value of boolean is %b ",a,d,c6,b);


        }


