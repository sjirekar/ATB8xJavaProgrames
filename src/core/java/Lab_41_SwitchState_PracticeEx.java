package core.java;

public class Lab_41_SwitchState_PracticeEx {
    public static void main(String[] args) {
        char ch = 'B';
        switch (ch)
        {
            default:
                System.out.println("Hello"); // Here default and matching will print -default as no break in default
            case 'A':
                System.out.println("65");
                break;
            case 'B':
                System.out.println("66");
                break;
        }
        System.out.println("End of loop");
    }
}
