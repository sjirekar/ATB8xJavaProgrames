package core.java;

public class Lab_23_IfElse_Condition {
    public static void main(String[] args) {
        /** //syntax//
        if (condition) {
         Code executes if condition is true
        }else
        {
        Code executes if condition is false
        }
        **/
        int age = 30;
        if(age>18)
        {
            System.out.println("Allowed to Vote");
        }
        else {
            System.out.println("Not Allowed to Vote");
        }
    }
}
