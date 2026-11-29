package AdvancedRecursion.Trees.AVLTrees;

public class TreeNode {
    int value;
    int height ;
    TreeNode leftChild ;
    TreeNode rightChild ;


    public TreeNode(){
        this.height = 1 ;
    }
    public TreeNode(int value){
        this.value = value;
        this.height = 1;
    }
    public TreeNode(int value, int height, TreeNode leftChild, TreeNode rightChild) {
        this.value = value;
        this.height = height;
        this.leftChild = leftChild;
        this.rightChild = rightChild;
    }


}

