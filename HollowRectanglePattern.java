// // Print a hollow rectangle pattern using nested loops and conditional statements.

// public class HollowRectanglePattern {
//     public static void main(String[] args) {
//         int n=4;
//         int m=5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=m;j++){
//                 if(i==1||j==1||i==n||j==m){
//                     System.out.print("*");
//                 }
//                 else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }



// Prints a hollow rectangle pattern using a user-defined method and nested loops.
public class HollowRectanglePattern{

    public static void hollow_rectangle(int totalRows,int totalCols){
        for(int i=1;i<=totalRows;i++){
            for(int j=1;j<=totalCols;j++){
                if(i==1||j==1||i==totalRows||j==totalCols){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        hollow_rectangle(4, 5);
    }
}
