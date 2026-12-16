// // Print Floyd's triangle using nested loops and an incrementing number variable.

// public class FloydsTriangle {
//     public static void main(String[] args) {
//         int n=5;
//         int number=1;
//         for(int i=1;i<=n;i++){
//         for(int j=1;j<=i;j++){
//          System.out.print(number+" ");
//          number++;
//         }
//         System.out.println();

//         }
//     }
// }


// Generates Floyd's Triangle using a counter variable and a user-defined function.

public class FloydsTriangle{
    public static void floys_triangle(int n){
        int counter=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        floys_triangle(5);
    }
}
