package core.java;

public class Lab_42_IfElseState_PracticeEx {
    public static void main(String[] args) {
        // a -> is vowel or consonant
        char ch = 'a';
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
            System.out.println(ch+ " Is Vowel" );
        }
        else {
            System.out.println(ch+ " Is consonant");
        }
    }
}
