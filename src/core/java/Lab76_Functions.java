package core.java;

public class Lab76_Functions {
    public static void main(String[] args) {
        function_type();
        String name = function_Type1();
        System.out.println(name);
        function_Type2("Nikita");
        String fullName = function_Type3("Suraj","Jirekar");
        System.out.println(fullName);
        int sum= function_type4(5,10);
        System.out.println(sum);


    }

    public static void function_type() {
        System.out.println("1.W/o Parameter w/o Return Type");
    }

    public static String function_Type1() {
        System.out.println("2.W/o Parameter but with Return Type");
        return "Suraj";
    }

    public static void function_Type2(String name) {
        System.out.println("3.With Parameter but w/o Return Type");
        System.out.println("You shared: " + name);
    }

    public static String function_Type3(String firstName, String lastName) {
        System.out.println("4.With Parameter with Return Type");
        System.out.println("You shared: " + firstName + lastName);
        return firstName + ' ' +lastName;
    }

    public static int function_type4(int a, int b)
    {
        System.out.println("4.With Parameter with Return Type");
        System.out.println("You provided two numbers for sum " +a+ ", " +b);
        return a+b;
    }
}