//This code inserts user given values into a Binary Search Tree
//This code also automatically performs AVL rotations.
// Balance Factor (-1,0,+1) is checked thoroughly for an AVL Tree.

import java.util.Scanner;

class AVLNode {
    int value;
    int height;
    AVLNode leftChild;
    AVLNode rightChild;

    AVLNode(int value) {
        this.value = value;
        height = 1;
    }
}

public class AVLTree {

    // Get height of a node
    static int getHeight(AVLNode node) {
        if (node == null)
            return 0;

        return node.height;
    }

    // Get balance factor
    static int getBalanceFactor(AVLNode node) {
        if (node == null)
            return 0;

        return getHeight(node.leftChild) - getHeight(node.rightChild);
    }

    // Right rotation
    static AVLNode rightRotate(AVLNode unbalancedNode) {

        AVLNode leftChild = unbalancedNode.leftChild;
        AVLNode middleSubtree = leftChild.rightChild;

        leftChild.rightChild = unbalancedNode;
        unbalancedNode.leftChild = middleSubtree;

        unbalancedNode.height =
                1 + Math.max(getHeight(unbalancedNode.leftChild),
                             getHeight(unbalancedNode.rightChild));

        leftChild.height =
                1 + Math.max(getHeight(leftChild.leftChild),
                             getHeight(leftChild.rightChild));

        return leftChild;
    }

    // Left rotation
    static AVLNode leftRotate(AVLNode unbalancedNode) {

        AVLNode rightChild = unbalancedNode.rightChild;
        AVLNode middleSubtree = rightChild.leftChild;

        rightChild.leftChild = unbalancedNode;
        unbalancedNode.rightChild = middleSubtree;

        unbalancedNode.height =
                1 + Math.max(getHeight(unbalancedNode.leftChild),
                             getHeight(unbalancedNode.rightChild));

        rightChild.height =
                1 + Math.max(getHeight(rightChild.leftChild),
                             getHeight(rightChild.rightChild));

        return rightChild;
    }

    // Insert a value into AVL tree
    static AVLNode insert(AVLNode currentNode, int value) {

        // Normal BST insertion
        if (currentNode == null)
            return new AVLNode(value);

        if (value < currentNode.value) {
            currentNode.leftChild =
                    insert(currentNode.leftChild, value);
        }
        else if (value > currentNode.value) {
            currentNode.rightChild =
                    insert(currentNode.rightChild, value);
        }
        else {
            return currentNode; // Ignore duplicate values
        }

        // Update height
        currentNode.height =
                1 + Math.max(getHeight(currentNode.leftChild),
                             getHeight(currentNode.rightChild));

        // Find balance factor
        int balanceFactor = getBalanceFactor(currentNode);

        // LL Case
        if (balanceFactor > 1 && value < currentNode.leftChild.value)
            return rightRotate(currentNode);

        // RR Case
        if (balanceFactor < -1 && value > currentNode.rightChild.value)
            return leftRotate(currentNode);

        // LR Case
        if (balanceFactor > 1 && value > currentNode.leftChild.value) {
            currentNode.leftChild =
                    leftRotate(currentNode.leftChild);

            return rightRotate(currentNode);
        }

        // RL Case
        if (balanceFactor < -1 && value < currentNode.rightChild.value) {
            currentNode.rightChild =
                    rightRotate(currentNode.rightChild);

            return leftRotate(currentNode);
        }

        return currentNode;
    }

    // Inorder traversal
    static void inorder(AVLNode currentNode) {

        if (currentNode != null) {
            inorder(currentNode.leftChild);
            System.out.print(currentNode.value + " ");
            inorder(currentNode.rightChild);
        }
    }

    // Display tree structure
    static void displayTree(AVLNode currentNode, String space) {

        if (currentNode == null)
            return;

        displayTree(currentNode.rightChild, space + "    ");

        System.out.println(space + currentNode.value);

        displayTree(currentNode.leftChild, space + "    ");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AVLNode root = null;

        System.out.print("Enter number of elements: ");
        int numberOfElements = scanner.nextInt();

        System.out.println("Enter the elements:");

        for (int i = 0; i < numberOfElements; i++) {

            int value = scanner.nextInt();

            root = insert(root, value);
        }

        System.out.println("\nInorder traversal:");
        inorder(root);

        System.out.println("\n\nAVL Tree:");
        displayTree(root, "");

        scanner.close();
    }
}