package core.java;

public class Lab_39_SwitchState_PracticeEx {
    public static void main(String[] args) {
        int item = 003;
        switch (item)
        {
            case 001 -> System.out.println("It's a laptop");
            case 002 -> System.out.println("It's a desktop");
            case 003,004 -> System.out.println("It's a mobile phone");
            default -> System.out.println("Hello");
        }
    }
}
