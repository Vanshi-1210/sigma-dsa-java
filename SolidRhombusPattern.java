// // Program to print a solid rhombus star pattern using nested for loops.

// public class SolidRhombusPattern {
//     public static void main(String[] args) {
//         int n=5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=n;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// Prints a solid rhombus pattern using nested loops and a user-defined function.


public class SolidRhombusPattern{
    public static void Rhombus_pattern(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Rhombus_pattern(5);
        
    }
}
