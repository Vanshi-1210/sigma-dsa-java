// // Print a 0-1 triangle pattern using nested loops and even-odd conditions.

// public class ZeroOneTriangle {
//     public static void main(String[] args) {
//         int n=5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 int sum=i+j;
//                 if(sum%2==0){
//                     System.out.print("1"+" ");
//                 }
//                 else{
//                     System.out.print("0"+" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }


// Generates a 0-1 triangle pattern using nested loops and an if-else condition.
// Uses the (i + j) parity check to print alternating 1s and 0s.
// Implemented using a user-defined function zero_one_triangle().


public class ZeroOneTriangle{
    public static void zero_one_triangle(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1"+" ");
                }
                else{
                    System.err.print("0"+" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        zero_one_triangle(5);
    }
}
