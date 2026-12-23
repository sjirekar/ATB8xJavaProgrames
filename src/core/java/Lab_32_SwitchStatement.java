package core.java;

public class Lab_32_SwitchStatement {
    public static void main(String[] args) {
        //1:Monday.2:Tuesday,3:Wednesday,4:Thursday,5:Friday,6:Saturday:7:Sunday
        //use switch case statements to print the week
        int day = 2;
        switch (day)
        {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
           default:
                System.out.println("No Idea Which Day it is");
                break;
        }
        System.out.println("End of loop");

        //if break statement is not use, then the case will be executed until the break statements is found.
    }
}
