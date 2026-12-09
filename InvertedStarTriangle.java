// // Program to print an inverted right-angled star triangle using nested for loops

// public class InvertedStarTriangle {
//     public static void main(String[] args) {
//         for(int i=4;i>=1;i--){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// Prints an inverted star pattern by decreasing the number of stars in each row.

// public class practice{
//     public static void main(String[] args) {
//         int n=4;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i+1;j++){
//              System.out.print("*");
//             }
//             System.out.println();
//         }

//     }
// }


// Method 3: Prints an inverted star triangle using the condition i + j <= n + 1.


public class InvertedStarTriangle{
    public static void main(String[] args) {
        int n=5;
     for(int i=1;i<=n;i++){
        for(int j=1;j<=n;j++){
             if(i+j<=n+1){
                System.out.print("*"+" ");
             }
             else{
                System.out.print(" ");
             }
        }
        System.out.println();
     }
    }
}



