// This program calculates the average of three numbers using a user-defined function.

import java.util.*;
public class AverageUsingFunction {

    public static double calculateAverage(double x,double y,double z){
       return (x+y+z)/3;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first value:");
        double x=sc.nextDouble();
        System.out.print("Enter second value:");
        double y=sc.nextDouble();
        System.out.print("Enter third value:");
        double z=sc.nextDouble();

        System.out.println(calculateAverage(x, y, z));
        sc.close();
        

    }
}
