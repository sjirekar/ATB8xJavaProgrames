package core.java;

public class Lab_31_IfElse_PracticeEx {
    //Grade Calculator
    //Write a program that calculate and displays grade based on the marks
    //A : 90-100;
    //B : 80-89;
    //A : 70-79;
    //A : 60-69;
    //A : 0-59;
    public static void main(String[] args) {
        int score = 89;
        char grade = 'F';
        if(score>=90 && score<=100)
        {
            grade = 'A';
        } else if (score>=80 && score<=89) {
            grade = 'B';
        }else if (score>=70 && score<=79) {
            grade = 'C';
        }else if (score>=60 && score<=69) {
            grade = 'D';
        }else if (score<=0 || score>100) {
            grade = '0';
        }else {
            grade = 'F';
        }
        System.out.println(grade);
    }
}
