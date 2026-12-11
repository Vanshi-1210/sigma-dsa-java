// User-defined method to check whether a number is even

import java.util.*;
public class IsEvenUsingMethod {

    public static boolean isEven(int n){
        if(n%2==0){
            return true;
        }
        return false;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter value of n:");
        int n=sc.nextInt();
        System.out.println(isEven(n));
        sc.close();
    }
}
