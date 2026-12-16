package AdvancedRecursion.Trees.AVLTrees;

import java.util.LinkedList;
import java.util.Queue;

public class Avl {

    public static int getHeight(TreeNode root){

        return root == null ? 0 : root.height ;

    }
    public static int balanceFactor(TreeNode root){

         if(root == null ){
             return 0 ;

         }
        return getHeight(root.leftChild) - getHeight(root.rightChild) ;

    }

    public static int heightOfAvlTree(TreeNode root){

        if(root == null) return 0 ;

        int leftChild = heightOfAvlTree(root.leftChild) ;
        int rightChild = heightOfAvlTree(root.rightChild);

        return 1+Math.max(leftChild , rightChild);
    }

    public static TreeNode llRotation(TreeNode root){

       TreeNode tempNode = root.leftChild ;
       root.leftChild = tempNode.rightChild ;
       tempNode.rightChild = root ;

       root.height = heightOfAvlTree(root);
       tempNode.height = heightOfAvlTree(tempNode) ;

        return tempNode ;


    }

    public static TreeNode rrRotation(TreeNode root){

        TreeNode pr = root.rightChild ;
        TreeNode prl = pr.leftChild ;

        root.rightChild = prl ;
        pr.leftChild = root ;

        root.height = heightOfAvlTree(root);
        pr.height = heightOfAvlTree(pr) ;
        return pr ;

    }

    public static TreeNode rlRotation(TreeNode root){
        TreeNode pr = root.rightChild ;
        TreeNode prl = pr.leftChild ;

        pr.leftChild = prl.rightChild ;
        root.rightChild = prl.leftChild ;

        prl.leftChild = root ;
        prl.rightChild = pr ;

        root.height = heightOfAvlTree(root);
        prl.height = heightOfAvlTree(prl) ;
        pr.height = heightOfAvlTree(pr) ;

        return prl ;


    }

    public static TreeNode lrRotation(TreeNode root){

        TreeNode pl = root.leftChild ;
        TreeNode plr = pl.rightChild ;

//       Side Nodes Balanced
        pl.rightChild = plr.leftChild ;
        root.leftChild = plr.rightChild ;

//        Main Nodes update

        plr.leftChild = pl;
        plr.rightChild = root ;

        root.height = heightOfAvlTree(root) ;
        plr.height = heightOfAvlTree(plr );
        pl.height = heightOfAvlTree(pl) ;

        return plr ;



    }

    public static TreeNode insertInAVLTree(TreeNode root , int key){

        if(root == null){
            return new TreeNode(key);
        }

        if(key < root.value){
            root.leftChild = insertInAVLTree(root.leftChild , key) ;
        }

        if( key > root.value){
            root.rightChild = insertInAVLTree(root.rightChild , key) ;
        }

        root.height = 1+Math.max(getHeight(root.leftChild) , getHeight(root.rightChild)) ;

        if(balanceFactor(root)==2 && balanceFactor(root.leftChild)==1) return llRotation(root) ;
        else if(balanceFactor(root)==2 && balanceFactor(root.leftChild)==-1 ) return lrRotation(root) ;
        else if(balanceFactor(root)==-2 && balanceFactor(root.rightChild)==-1) return rrRotation(root) ;
        else if(balanceFactor(root)==-2 && balanceFactor(root.rightChild)==1) return rlRotation(root) ;

        return root ;

    }

    public static void display(TreeNode root){

        if(root == null){
            return ;

        }

        display(root.leftChild) ;
        System.out.println(root.value) ;
        display(root.rightChild) ;

    }

    public static void printTree(TreeNode root) {

        if (root == null) return;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                System.out.print(node.value + "(" + node.height + ") ");

                if (node.leftChild != null)
                    queue.add(node.leftChild);

                if (node.rightChild != null)
                    queue.add(node.rightChild);
            }

            System.out.println();
        }
    }



}
