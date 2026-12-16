package UCA.Graph.CycleDetection;

import java.util.ArrayList;
import java.util.List;

public class CycleDetectionInUndirectedGraph {

    public static  class Graph{

        int n ;
        List<List<Integer>> adjList ;

        public Graph(int n){
            this.n = n ;
            adjList = new  ArrayList<>();

            for(int i = 1 ; i<= n ; i++){
                adjList.add(new ArrayList<>()) ;

            }
        }

        public void addEdge(int u , int v){
            adjList.get(u).add(v) ;
            adjList.get(v).add(u) ;

        }

        public boolean checkCycle(){

            boolean []visited = new boolean[n+1];
            for(int  i = 1 ; i<=n ; i++){
                if(!visited[i]){
                    if(hasCycle(i , 0 , visited)){
                        return true ;

                    }
                }
            }
            return false ;

        }

        public boolean hasCycle(int node , int parent , boolean []visited){

            visited[node] = true ;

            for(int neighbour : adjList.get(node)){

                if(!visited[neighbour]){

                    if(hasCycle(neighbour , node , visited)){

                        return true ;
                    }
                }
                else if(neighbour !=parent){

                    return true ;
                }
            }

            return false ;

        }
    }

    public static void main(String[] args) {

        Graph graph = new Graph(4) ;
        graph.addEdge(1,2) ;
        graph.addEdge(1,3) ;
        graph.addEdge(2,4) ;
        graph.addEdge(2,5) ;
        graph.addEdge(3,6) ;

    }
}
