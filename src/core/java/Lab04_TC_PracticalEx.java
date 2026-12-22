package core.java;

public class Lab04_TC_PracticalEx {
    public static void main(String[] args) {
        //Ex - Widening
        byte a = 15;
        int b = a; // Implicit Type Casting > Allowed
        System.out.println(b);
        int c = (int)a; // Explicit Type Casting > Allowed
        System.out.println(c);

        //Ex - Narrowing:
        long tel_phone_no = 9090909090l;
        //int f = tel_phone_no; // Implicit Type Casting > Not Allowed
        int f = (int)tel_phone_no;// Explicit Type Casting > Allowed
        System.out.println(f); // Narrowing > Loss of data

    }
}
