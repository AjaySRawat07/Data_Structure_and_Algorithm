import java.util.*;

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
    // column are constants that's why we started from column
    for(int j = 0; j < arr[0].length; j++){
        // pattern here for wavy
        if(j % 2 == 0){
            for(int i = 0; i < arr.length; i++){
                System.out.print(arr[i][j] + "\t");
            }
        }
        else{
            for(int i = arr.length - 1; i >= 0; i--){
                System.out.print(arr[i][j] + "\t");
            }
        }

        System.out.println();
    }
}
}