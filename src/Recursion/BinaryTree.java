package Recursion;

public class BinaryTree {

    public static int numOfNodes (Node node){
        if(node == null) return 0;
        else{
            return 1+numOfNodes(node.right)+ numOfNodes(node.left);}
    }

    public static int sumValueOfNodes (Node node){
        if(node == null) return 0;
        else{
            return node.key+sumValueOfNodes(node.right)+sumValueOfNodes(node.left);
        }
    }

//    public static boolean balancedTree (Node node){
//        if((node.right == null && node.left !=null) || (node.left==null && node.right !=null)) return false;
//        else return balancedTree(node);
//
//    }

    public static int highestOfTree (Node node){
        if(node == null) return 0;
        return 1+ Math.max(highestOfTree(node.left),highestOfTree(node.right));
    }


    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.left.left=new Node(5);
        System.out.println(numOfNodes(root));
        System.out.println(sumValueOfNodes(root));
        System.out.println(highestOfTree(root));
        // System.out.println(balancedTree(root));
    }
}
