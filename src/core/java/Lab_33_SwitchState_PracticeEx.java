package core.java;

public class Lab_33_SwitchState_PracticeEx {
    public static void main(String[] args) {
        //Web Automation,
        //I will ask user which browser you want me to run the code.
        //Chrome: execute chrome
        //Firefox: execute firefox
        //Edge: execute edge
        String browser = "edge";
        switch (browser)
        {
            case "chrome":
                System.out.println("Starting the Chrome Browser");
                break;
            case "firefox":
                System.out.println("Starting the Firefox Browser");
                break;
            case "edge":
                System.out.println("Starting the Edge Browser");
                break;
            default:
                System.out.println("No idea which browser is running");
                break;
        }
        System.out.println("End of the loop");
    }
}
