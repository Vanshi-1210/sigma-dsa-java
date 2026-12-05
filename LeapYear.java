// Program to check whether a given year is a leap year or not using conditional statements.
import java.util.*;
public class LeapYear{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year:");
        int year=sc.nextInt();
        if(year%4==0 && year%100!=0){
            System.out.println("Year is leap year");
        }
        else if(year%400==0){
            System.out.println("Year is leap year");
        }
        else{
            System.out.println("Year is not a Leap year");
        }
        sc.close();
    }
}