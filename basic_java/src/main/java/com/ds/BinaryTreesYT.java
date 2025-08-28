package com.ds;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreesYT {

    static class Node{
        int data ;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int indx = -1;
        public static Node buildTree(int nodes[]){
            indx++;
            if(nodes[indx] == -1){
                return null;
            }
            Node  newNode = new Node(nodes[indx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

        //PREORDER traversal
        /*
        1) Root subtree
        2) left subtree
        3) right subtree
        */
        public static void preorder(Node root){ // Big (n) big of N time complexity
            if(root == null){
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);

        }

        //INORDER traversal
        /*
        1) left subtree
        2) root subtree
        3) right subtree
        */
        public static void inorderTraversal(Node root){ // big of n
            if(root == null){
                return;
            }
            inorderTraversal(root.left);
            System.out.print(root.data+" ");
            inorderTraversal(root.right);
        }

        //POSTORDER traversal
        /*
        1) left subtree
        2) right subtree
        3) root subtree
        */
        public static void postorder(Node root){ // big of n
            if(root == null){
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.data);

        }

        //LEVEL order traversal O(n)
        /*
        1) left subtree
        2) root subtree
        3) right subtree
        */

        public static void levelOrder(Node root){
            Queue<Node> queue = new LinkedList<>();
            queue.add(root);
            queue.add(null);

            while (!queue.isEmpty()){
                if(root == null){
                    return;
                }
                Node currentNode = queue.remove();
                if(currentNode == null){
                    System.out.println();
                    if(queue.isEmpty()){
                        break;
                    }else {
                        queue.add(null);
                    }
                }else {
                    System.out.println(currentNode.data+ " ");
                    if(currentNode.left != null){
                        queue.add(currentNode.left);
                    }
                    if(currentNode.right != null ){
                        queue.add(currentNode.right);
                    }
                }

            }

        }


        /*Count of all nodes*/
        // left side node count + right side node count + 1 and send it to upper level

        public static int countNodes(Node root){ //N
            if (root == null ){
                return 0;
            }

            int leftCountNode = countNodes(root.left);
            int rightCountNode = countNodes(root.right);

            return leftCountNode + rightCountNode + 1;
        }

        public static int sumOfcountNodes(Node root){
            if (root == null ){
                return 0;
            }

            int leftCountNode = sumOfcountNodes(root.left);
            int rightCountNode = sumOfcountNodes(root.right);

            return leftCountNode + rightCountNode + root.data;
        }


    }




    public static void main(String[] args) {
        int nodes[] = {1,2,4,-1, -1, 5,-1,-1,3,-1,6,-1,-1};
        BinaryTree binaryTree = new BinaryTree();
        Node root = binaryTree.buildTree(nodes);
        System.out.println(root.data+" ");
        //binaryTree.preorder(root);
        binaryTree.inorderTraversal(root);
        binaryTree.postorder(root);
        binaryTree.levelOrder(root);
        System.out.println("Node Counts " + binaryTree.countNodes(root));
        System.out.println("Node Sums " + binaryTree.sumOfcountNodes(root));
    }
}
