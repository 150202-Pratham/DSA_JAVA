package UCA.Graph.TopologicalSortQuestions;

import java.util.ArrayList;
import java.util.List;

public class EventualSafeState {
    public static List<Integer> eventualSafeState(int [][]graph){

        List<Integer> list  = new ArrayList<>() ;
        int n  = graph.length ;

        int []state = new int[n+1] ;

        for(int i = 0 ; i < n ; i++){

            if(dfs(i , graph , state)){

                list.add(i) ;

            }
        }
        return list ;

    }

    public static boolean dfs(int i , int [][]graph , int []state){

        if(state[i]==1){
            return false ;

        }

        if(state[i]==2){
            return true ;

        }

        state[i] = 1 ;
        for(int neigh : graph[i]){

            if(!dfs(neigh , graph , state)){

                return false ;

            }
        }

        state[i] = 2 ;
        return true ;


    }

    public static void main(String[] args) {

        int[][]graph = {{1,2},{2,3},{5},{0},{5},{},{}} ;
        List<Integer> result = eventualSafeState(graph) ;

        for(int value :result){
            System.out.print(value+" ");

        }



    }
}
