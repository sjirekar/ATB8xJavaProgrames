package core.java;

public class Lab_09_Inc_Dec_PracticeEx {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(a++ + ++a);
        // Line no | a | Expression |
        //  5      | 10|  NA        |
        //  6      | 10 (a++)>11 and (++a)>12 | 10 + 12| // here a = 11 after a++, later 12 due to ++a
        System.out.println(a); // here we used the ++a value so value is 12

        //Step	Operation	Value used	Value of a afterward
        //1	    int a = 10	10	        10
        //2	    a++	        10	        11
        //3	    ++a	        12	        12
        //4	    10 + 12	    22	        12

        //Post-increment (a++) → First USE, then INCREASE.

        //Pre-increment (++a) → First INCREASE, then USE.

        //Java evaluates the operands of + from left to right.
    }
}
