//Compact class---.No class name,no package name and no static void main method
//This is usefull only for learning purpose not for real time projects
//JDK 25 Feature --->
void main()
   // public static void main(String[] args)
    {
        System.out.println("this is new");
        //variable : Temp storage of value

        //Scope of variable is only for the time of execution
        //gets created at the start of the execution 'and' it is destroyed once the execution 'and' it is destroyed once it is completed

      //diff data types in java
      //  1.primative int,char,boolean,long,float,double,byte,short,long
       // 2.non-primative----> String,Array,list,Set, etc-----

        //Syntax: dataType variableName;
        //Java is a statically typed programing language-->Always we need to associate data type with the variable name

        int a1;
// Range: -2^31 to 2^31 - 1
// Size: 4 bytes in JVM

        char b2;
// Stores a single Unicode character like 'a', 'L', '%', ' ', '8'
// Range: 0 to 65,535 (unsigned)
// Size: 2 bytes in JVM

       double c3;
// Stores decimal numbers with high precision (~15–16 digits)
// Size: 8 bytes in JVM

        float d4;
// Stores decimal numbers with single precision (~6–7 digits)
// Size: 4 bytes in JVM

       byte e5;
// Range: -128 to 127
// Size: 1 byte in JVM

        long f6;
// Range: -2^63 to 2^63 - 1
// Size: 8 bytes in JVM

        boolean g7;
// Stores true or false
// Size: JVM dependent (typically 1 byte, not 1 bit)

      short h8;
// Range: -32,768 to 32,767
// Size: 2 bytes in JVM

        //Syntax of initializing a variable:
        a1 = -28284;
        b2 = 't';
        c3 = 95.2412;
        d4 = 921.124f; // use the letter 'f' at the end to let the compiler know that it is a float value
        e5 = -92;
        f6 = 9285293578325823L; // use the letter 'L' at the end to let the compiler know that it is a long value
        g7 = false;
        h8 = -5000;

        System.out.println(a1-b2+c3/d4);





    }





