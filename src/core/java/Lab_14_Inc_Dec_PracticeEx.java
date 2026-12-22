package core.java;

public class Lab_14_Inc_Dec_PracticeEx {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(a-- + a-- + a--);
        //10 + 9 + 8 = 27
        //a=7
        System.out.println(a);
        //Value Breakdown
        //Step	Operation	Value used	Value of a afterward
        //1	    int a = 10	    10	        10
        //2	    First a--	    10	        9
        //3	    Second a--	    9	        8
        //4	    Third a--	    8	        7
        //5	    Addition	    27	        7
    }
}
