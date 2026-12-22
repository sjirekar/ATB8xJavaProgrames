package core.java;

public class Lab_10_Inc_Dec_PracticeEx {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(++a + ++a);
        //11(stored to a) + 12(stored to a) = 23
        System.out.println(a); //12

        //Value Breakdown
        //Step	Operation	Value used	Value of a afterward
        //1	    int a = 10	    10	        10
        //2	    First ++a	    11	        11
        //3	    Second ++a	    12	        12
        //4	    11 + 12	        23	        12


    }
}
