package core.java;

public class Lab_11_Inc_Dec_PracticeEx {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(++a + a++ + a++);
        //11(increment first, use later a=11) + 11(use first, increment later> a=12) + 12(user first, increment later a=13)  = 34
        //11 + 11 + 12 = 34
        System.out.println(a);

    }
}
