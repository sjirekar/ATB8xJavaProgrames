package core.java;

public class Lab02_TC_PracticalEx {
    public static void main(String[] args) {
        long phone_no = 9876543210l;
        //short s = phone_no; // Invalid > Implicit type-casting not allowed
        short s1 = (short)phone_no; // Valida > Explicit type-casting allowed > But loss of data.
        System.out.println(s1);
    }
}
