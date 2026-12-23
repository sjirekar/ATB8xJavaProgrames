package core.java;

public class Lab57_IFLoop_PracticeEx {
    //Print all even numbers from 0 to 50
    public static void main(String[] args) {
        for (int i = 0; i <=50; i++) {
            if (i%2==0)
            {
                System.out.println("Number is even: "+i);
            }
            else {
                System.out.println("Number is odd: "+i);
            }
        }
    }
}
