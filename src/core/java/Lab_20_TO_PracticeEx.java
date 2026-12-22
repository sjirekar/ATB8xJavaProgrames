package core.java;

public class Lab_20_TO_PracticeEx {
    public static void main(String[] args) {
        int score = 85;
        //String Grade -->
        //score >= 90 -> A
        //score >= 80 -> B
        //score >= 70 -> C
        //Create code using ternary operator
        String grade = score >= 90 ? "A" :
                       score >= 80 ? "B" :
                       score >= 70 ? "C" : "D";
        System.out.println(grade);
        //📊 Execution Breakdown
        //Step	Condition	    Result	        Action
        //1	    85 >= 90	    False ❌	    Check next
        //2	    85 >= 80	    True ✅	        Select B
        //3	    85 >= 70	    Not checked	    Skipped
        //4	    Default "D"	    Not checked	    Skipped
        //Easy Trick to Remember
        //
        //Think of the ternary operator as a shortcut for if-else.
        //
        //Normal if-else:
        //
        //if (score >= 90) {
        //    grade = "A";
        //} else if (score >= 80) {
        //    grade = "B";
        //} else if (score >= 70) {
        //    grade = "C";
        //} else {
        //    grade = "D";
        //}

    }
}
