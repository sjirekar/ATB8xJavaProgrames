package core.java;

public class Lab_13_Inc_Dec_PracticeEx {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(--a + a++ + a--);
        //9 + 9 + 10 =  28
        //9
        System.out.println(a);
        //Value Breakdown
        //Step	Operation	Value used	Value of a afterward
        //1	    int a = 10	    10	        10
        //2	    --a	            9	        9
        //3	    a++	            9	        10
        //4	    a--	            10	        9
        //5	    Addition	    28	        9

    }


}
