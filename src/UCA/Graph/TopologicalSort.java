package UCA.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort {
    public static class Graph{
        int n ;
        List<List<Integer>> adj ;

        public Graph(int n){
            this.n = n  ;
            adj = new ArrayList<>() ;

            for(int i = 0 ; i<=n ; i++){
                adj.add(new ArrayList<>()) ;

            }
        }

        public void addEdge(int u , int v){
            adj.get(u).add(v) ;

        }
        public void topoSort (){
            int []indegree = new int[n+1] ;

            for(int i = 1 ; i<=n ; i++){

                for(int neighbour : adj.get(i)){

                    indegree[neighbour] ++ ;

                }
            }

            Queue<Integer> q = new LinkedList<>() ;

            for(int i = 1 ; i<indegree.length ; i++){

                if(indegree[i]==0){
                    q.add(i) ;
                }
            }

            List<Integer> list = new ArrayList<>() ;

            while(!q.isEmpty()){

                int node = q.poll();
                list.add(node) ;

                for(int neighbour : adj.get(node)){
                    indegree[neighbour] -- ;

                    if(indegree[neighbour]==0){
                        q.offer(neighbour);

                    }
                }
            }

            for(int i = 0 ; i<list.size() ; i++){
                System.out.print(list.get(i) + " ") ;

            }

            System.out.println();

            if(list.size()!=n){
                System.out.println("Cycle Detected") ;
            }
            else{

                System.out.println(" NO Cycle Detected") ;
            }

        }




    }
    public static void main(String[] args) {

        Graph gp = new Graph(7) ;
        gp.addEdge(1,2) ;
        gp.addEdge(2,3) ;
        gp.addEdge(3,4) ;
        gp.addEdge(4,5) ;
        gp.addEdge(5,2) ;
        gp.addEdge(6,7) ;
        gp.addEdge(6,2) ;


        gp.topoSort ();

    }


}
