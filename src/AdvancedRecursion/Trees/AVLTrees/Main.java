package AdvancedRecursion.Trees.AVLTrees;

public class Main {

    public static void main(String[] args)  throws Exception{

        TreeNode root = null ;
        Avl obj1 = new Avl() ;

        root = obj1.insertInAVLTree(root, 10) ;
        root = obj1.insertInAVLTree(root, 20) ;
        root = obj1.insertInAVLTree(root , 30) ;


//        obj1.display(output);

        obj1.printTree(root) ;

    }


}
