package core.java;

import java.util.Scanner;

public class Lab71_IfLoopTriangleClassifier_PracticeEx {
    public static void main(String[] args) {
// ✅ Triangle Classifier (If)
// Write a program that classifies a triangle based on its side lengths.
// Given three input values representing the lengths of the sides, determine
// if the triangle is equilateral (all sides are equal),
// isosceles (exactly two sides are equal), or
// scalene (no sides are equal).
// Use an if-else statement to classify the triangle.
// side1, side2, side3 ->
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side1:" );
        double side1 = sc.nextDouble();
        System.out.println("Enter the side2:" );
        double side2 = sc.nextDouble();
        System.out.println("Enter the side3:" );
        double side3 = sc.nextDouble();
        if(side1>=1 && side2>=2 && side3>=1) {
            if (side1 == side2 && side1 == side3 && side2 == side3) {
                System.out.println("Equilateral Triangle");
            } else if (side1 == side2 || side1 == side3 || side2 == side3) {
                System.out.println("Isosceles Triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        }else {
            System.out.println("Please enter valid sides");
        }

    }
}

/*Secured from All the way/*
//
//package core.java;
//
//import java.util.Scanner;
//
//public class Lab71_IfLoopTriangleClassifier_PracticeEx {
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        double side1, side2, side3;
//
//        // Validate side1
//        System.out.println("Enter side1:");
//        if (!sc.hasNextDouble()) {
//            System.out.println("Invalid input! Enter numbers only.");
//            return;
//        }
//        side1 = sc.nextDouble();
//
//        // Validate side2
//        System.out.println("Enter side2:");
//        if (!sc.hasNextDouble()) {
//            System.out.println("Invalid input! Enter numbers only.");
//            return;
//        }
//        side2 = sc.nextDouble();
//
//        // Validate side3
//        System.out.println("Enter side3:");
//        if (!sc.hasNextDouble()) {
//            System.out.println("Invalid input! Enter numbers only.");
//            return;
//        }
//        side3 = sc.nextDouble();
//
//        // Check NaN and Infinity
//        if (!Double.isFinite(side1) ||
//                !Double.isFinite(side2) ||
//                !Double.isFinite(side3)) {
//
//            System.out.println("Invalid input! Enter finite numbers only.");
//
//        }
//
//        // Check positive sides
//        else if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
//
//            System.out.println("Invalid sides! Values must be greater than 0.");
//
//        }
//
//        // Check triangle validity
//        else if (side1 + side2 <= side3 ||
//                side1 + side3 <= side2 ||
//                side2 + side3 <= side1) {
//
//            System.out.println("Invalid Triangle! These sides cannot form a triangle.");
//
//        }
//
//        // Equilateral triangle
//        else if (side1 == side2 && side2 == side3) {
//
//            System.out.println("Equilateral Triangle");
//
//        }
//
//        // Isosceles triangle
//        else if (side1 == side2 ||
//                side1 == side3 ||
//                side2 == side3) {
//
//            System.out.println("Isosceles Triangle");
//
//        }
//
//        // Scalene triangle
//        else {
//
//            System.out.println("Scalene Triangle");
//
//        }
//
//        sc.close();
//    }
//}
//}
 */