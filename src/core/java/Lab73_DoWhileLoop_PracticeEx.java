package core.java;

public class Lab73_DoWhileLoop_PracticeEx {
    public static void main(String[] args) {
        //Print first 5 even numbers using do-while loop
        int num =2;
        int count =1;
        do {
            System.out.println(num);
            num = num+2;
            count++;
        }while (count<=5);
    }
}
