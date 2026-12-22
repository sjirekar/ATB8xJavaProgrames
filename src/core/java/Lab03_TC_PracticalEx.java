package core.java;

public class Lab03_TC_PracticalEx {
    public static void main(String[] args) {
        int course = 100;
        float gst = 18.45f;
        //int total_price = course+gst; // Narrowing: Implicit - JVM - Invalid
        //float total_price = course+gst; //Widening - Allowed > As simple calculation
        //System.out.println(total_price);
        // but as stubborn one we need total_price in int only
        int total_price = course + (int)gst; // Narrowing - Explicit - JVM - Allowed
        System.out.println(total_price); // Loss of data.

    }
}
