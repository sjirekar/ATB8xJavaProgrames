package core.java;

public class Lab_05_Increment_Decrement_Operators {
    public static void main(String[] args) {
        //Increment (++) and Decrement (--) -> Operators
        // Pre and Post
        //Pre-Increment -> ++operand
        //Value is incremented first and then stored in result
        int a = 10; // Value of a = 10
        int b = ++a; // Value of a is incremented first to 11 and then store to a, which is = b
        System.out.println(a); //so value of a will be 11
        System.out.println(b); //so value of b will be 11

        //Another ex:
        int c = 20;
        System.out.println(++c); // here printing the value of c, but first increment it
        System.out.println(c); // so incremented value

        //Post-Increment -> operand++
        //Value is stored/printed first and then incremented, after that next line incrementation is done and proceeded
        int a_post = 15;
        System.out.println(a_post++);//added increment operator, till line 15 value is a_post is 15,after that if a_post is used its incremented one
        System.out.println(a_post);
    }
}
