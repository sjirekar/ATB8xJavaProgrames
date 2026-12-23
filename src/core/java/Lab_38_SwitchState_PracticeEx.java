package core.java;

public class Lab_38_SwitchState_PracticeEx {
    public static void main(String[] args) {
        int item = 004;
        switch (item)
        {
            case 001,002,003:
                System.out.println("This is electronic gadget");
                break;
            case 004,005,006:
                System.out.println("This is mechanical gadget");
                break;
            default:
                System.out.println("None");
        }
    }
}
