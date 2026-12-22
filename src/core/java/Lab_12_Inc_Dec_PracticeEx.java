package core.java;

public class Lab_12_Inc_Dec_PracticeEx {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(--a + a-- + a--);
        //9 + 9 + 8 = 26
        //a = 7
        System.out.println(a);
        //Value Breakdown
        //Step	Operation	Value used	Value of a afterward
        //1	    int a = 10	    10	        10
        //2	    --a	            9	        9
        //3	    First a--	    9	        8
        //4	    Second a--	    8	        7
        //5	    Addition	    26	        7
    }
}
