import java.util.*;

class Main {
public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    int r1 = scn.nextInt();
    int c1 = scn.nextInt();

    // array - 1 
    int[][] arr1 = new int[r1][c1];
    // putting value on array
    for(int i = 0; i < r1; i++){
        for(int j = 0; j < c1; j++){
            arr1[i][j] = scn.nextInt();
        }
    }

    // array - 2
    int r2 = scn.nextInt();
    int c2 = scn.nextInt();

    int[][] arr2 = new int[r2][c2];
    // putting value on array
    for(int i = 0; i < r2; i++){
        for(int j = 0; j < c2; j++){
            arr2[i][j] = scn.nextInt();
        }
    }

    if(c1 != r2){
        System.out.println("Invalid input");
        return;
    }

    int prod[][] = new int[r1][c2];

    for(int i = 0; i < prod.length; i++){
        for(int j = 0; j < prod[0].length; j++){
            for(int k = 0; k < c1; k++){
                prod[i][j] += arr1[i][k] * arr2[k][i]; // logic here arr1 runs in rows && arr2 runs in cols
            }
        }
    }

    for(int i = 0; i < prod.length; i++){
        for(int j = 0; j < prod[0].length; j++){
            System.out.print(prod[i][j] + "\t");
        }
        System.out.println();
    }

    }
}