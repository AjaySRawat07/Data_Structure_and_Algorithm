import java.util.*;

// 3D-array || Matrix Array
class Main {
public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    int n = scn.nextInt();
    int m = scn.nextInt();

    int[][] arr = new int[n][m];
    // putting value on array
    for(int i = 0; i < n; i++){
        for(int j = 0; j < m; j++){
            arr[i][j] = scn.nextInt();
        }
    }

    for(int i = 0; i < arr.length; i++){ // this arr length from memory wala array
        for(int j = 0; j < arr[i].length; j++){
            System.out.print(arr[i][j] + "\t");
        }
        System.out.println();
    }
    }
}