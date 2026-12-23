package core.java;

public class Lab60_IFLoop_PracticeEx {
    public static void main(String[] args) {
        for (int i = 0; i < 10; ++i) {
            System.out.println(i);
        }
        System.out.println("--------");
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
        System.out.println("---------");
        for (char ch='A';ch<='Z';ch++)
        {
            System.out.println(ch);
            if (ch=='P'){
            break;
            }
        }
    }
}
