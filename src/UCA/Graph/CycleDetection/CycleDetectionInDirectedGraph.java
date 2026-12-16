package UCA.Graph.CycleDetection;

import java.util.ArrayList;
import java.util.List;

public class CycleDetectionInDirectedGraph {

    public static class Graph{
        int n ;
        public static List<List<Integer>> adj ;

        public Graph(int n){
            this.n = n ;
            adj = new ArrayList<>();

            for(int i = 0 ; i<=n ; i++){
                adj.add(new ArrayList<>()) ;

            }
        }

        public static void addEdge(int u , int v){
            adj.get(u).add(v) ;

        }

        public boolean hasCycle(){
            int []state = new int[n+1] ;

            for(int i = 1 ; i<= n ; i++){

                if(state[i]==0){
                    if(checkCycle(i, state)){
                        return true ;


                    }
                }
            }

            return false ;


        }

        public static boolean checkCycle(int node , int []state){

            state[node] = 1 ;

            for(int neighbour : adj.get(node)){

                if(state[neighbour]==0) {
                    if (checkCycle(neighbour, state)) {
                        return true;
                    }
                }
                else if(state[neighbour]==1){
                    return true  ;
                }
            }

            state[node] = 2 ;

            return false ;

        }

    }

    public static void main(String[] args) {

       Graph gp = new Graph(6) ;

       gp.addEdge(1,2) ;
       gp.addEdge(2,3) ;
       gp.addEdge(3,6) ;
       gp.addEdge(3,4) ;
       gp.addEdge(6,1) ;
       gp.addEdge(5,2) ;

        System.out.println(gp.hasCycle()) ;

    }
}
