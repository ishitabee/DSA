//This code creates two sorted linked lists and merge them into one sorted linked list.

import java.util.*;

class MergeLinkedLists {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node createList(Scanner sc, int n) {
        Node head = null;
        Node tail = null;

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }

    static Node merge(Node first, Node second) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (first != null && second != null) {
            if (first.data < second.data) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }

            tail = tail.next;
        }

        if (first != null) {
            tail.next = first;
        } else {
            tail.next = second;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes in first list: ");
        int n1 = sc.nextInt();

        Node first = createList(sc, n1);

        System.out.print("Enter number of nodes in second list: ");
        int n2 = sc.nextInt();

        Node second = createList(sc, n2);

        Node result = merge(first, second);

        System.out.println("Merged sorted linked list:");

        while (result != null) {
            System.out.print(result.data + " ");
            result = result.next;
        }
    }
}
