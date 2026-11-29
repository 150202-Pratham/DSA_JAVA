package AdvancedRecursion.DynamicProgramming.SubsequenceDP;

import java.util.ArrayList;
import java.util.List;

public class SubsetSumCore {

    public static void subsetSum(int []arr , int ind , int sum , List<Integer> current){

        if(ind==arr.length){

            current.add(sum) ;
            return ;

        }

        subsetSum(arr , ind+1 , sum+arr[ind] , current);
        subsetSum(arr , ind+1 , sum, current);
    }
    public static void main(String[] args) {

        int []arr = {3,1,2} ;
        List<Integer> current = new ArrayList<>() ;

        subsetSum(arr,0,0 , current);

        System.out.println(current);

    }
}
