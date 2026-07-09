//Creating a Binary Tree using Java
// This Binary Tree comes under perfect, full, balanced and complete category.
//Time complexity (best/avg/worst) will all be O(n) where n will be the number of nodes.

class Node {
    int data;
    Node left;
    Node right;

    Node(int value) {
        data = value;
        left = null;
        right = null;
    }
}

public class BinaryTree {

    public static void main(String[] args) {

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        root.right.left = new Node(60);
        root.right.right = new Node(70);

        //Root is the starting/first Node
        System.out.println("Root = " + root.data);

        //The child nodes of 10 were 20 and 30
        //The child nodes of 20 were 40 and 50
        //The child nodes of 30 were 60 and 70

        System.out.println("Left Child of 20 = " + root.left.left.data);
        System.out.println("Right Child of 20 = " + root.left.right.data);

        System.out.println("Left Child of 30 = " + root.right.left.data);
        System.out.println("Right Child of 30 = " + root.right.right.data);

        
    }
}
