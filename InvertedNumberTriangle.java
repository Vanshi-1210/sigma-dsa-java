// // Print an inverted number triangle using nested loops.
// public class InvertedNumberTriangle {
//     public static void main(String[] args) {
//         int n=5;
//         for(int i=n;i>=1;i--){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j+" ");
//             }
//             System.out.println();
//         }
//     }
// }


// Prints an inverted number triangle using a user-defined function.

public class InvertedNumberTriangle{
    public static void inverted_half_pyramid_withNumbers(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        inverted_half_pyramid_withNumbers(5);
    }
}
