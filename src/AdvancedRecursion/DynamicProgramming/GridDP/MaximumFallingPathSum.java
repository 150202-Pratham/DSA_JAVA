package AdvancedRecursion.DynamicProgramming.GridDP;

import java.sql.SQLOutput;
import java.util.Scanner;

public class MaximumFallingPathSum {

    public static int calculatePathSum(int [][]arr , int i  , int j){

        if(i<0 || j<0 || i>=arr.length || j>=arr[0].length){
            return 0 ;

        }

        int directBelow = calculatePathSum(arr , i+1 , j) ;
        int directLeft = calculatePathSum(arr , i+1 , j-1) ;
        int directRight = calculatePathSum(arr , i+1 , j+1) ;

        return arr[i][j] + Math.max(directBelow , Math.max(directLeft , directRight)) ;

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in) ;
        int n = sc.nextInt();

        int [][]arr = new int[n][n] ;
        for(int i = 0 ; i<n ; i++){
            for(int j = 0 ; j<n ; j++){

                arr[i][j] = sc.nextInt() ;

            }
        }

        int max = Integer.MIN_VALUE ;

        for(int i = 0 ; i<arr.length ; i++){
            max = Math.max(max, calculatePathSum(arr , i , 0 ));

        }

        System.out.println(max);




    }
}
