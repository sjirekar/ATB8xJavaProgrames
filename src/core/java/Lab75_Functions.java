package core.java;

public class Lab75_Functions {
    //reusable block of code is - Functions
    //Two parts in Block:
    //1. Define: Define what the function will do: Block of code design to perform the particular task
    //2. Call: Calling of the function : For execution.
    //Parameter - Argument are same only
    //syntax:
    // accessModifier returnType functionName(parameterType parameterName)
    //{
    //    return value;
    //}
    public static void main(String[] args) {
    greet(); //2. Calling the Function
    greet();
    }

    //1. Defining the Function: No Return Type and No Argument
    public static void greet()
    {
        System.out.println("This is the Void Function Name: Hi ");
    }
}
