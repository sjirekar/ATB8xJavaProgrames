package core.java;

public class Lab01_TypeCasting {
    public static void main(String[] args) {
        //Widening : Smaller basket to bigger basket >
        byte a = 10;
        int b = a; // implicit type casting - JVM : Valid
        System.out.println(b);

        int b1 = (int)a; // explicit type casting - JVM : Valid
        System.out.println(b1);

        //Narrowing : Bigger basket to smaller basket
        int c = 300;
        //byte d = c; // // implicit type casting - JVM : Invalid >> JVM will not allow implicit narrowing
        byte d1 = (byte)c; // // Explicit type casting - JVM : Valid > Where loss of data happen
        System.out.println(d1);

    }
}
