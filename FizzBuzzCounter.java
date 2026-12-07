// Implement FizzBuzz using counter variables and conditional statements.

import java.util.*;
public class FizzBuzzCounter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n:");
        int n=sc.nextInt();
        int fizz=0;;
        int buzz=0;;
        for(int i=1;i<=n;i++){
            buzz++;
            fizz++;
            if(fizz==3 && buzz==5){
                fizz=0;
                buzz=0;
                System.out.println("fizzBuzz");
            }
            else if(fizz==3){
                fizz=0;
                System.out.println("Fizz");
            }
            else if(buzz==5){
                buzz=0;
                System.out.println("Buzz");
            }
            else{
                System.out.println(i);
            }
        }
        sc.close();
    }
}
