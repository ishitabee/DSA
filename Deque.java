//Java code for implementing Deques.
// Deques stand for Double Ended Queues

import java.util.Scanner;

public class Deque {

    static int[] deque = new int[5];
    static int front = -1;                  //indicates queue is empty
    static int rear = -1;

    // Insert at front
    static void insertFront(int value) {
        if (front == 0) {
            System.out.println("Cannot insert at front");
        } 
        else if (front == -1) {
            front = rear = 0;
            deque[front] = value;
        } 
        else {
            front--;
            deque[front] = value;
        }
    }

    // Insert at rear
    static void insertRear(int value) {
        if (rear == deque.length - 1) {
            System.out.println("Cannot insert at rear");
        } 
        else if (front == -1) {
            front = rear = 0;
            deque[rear] = value;
        } 
        else {
            rear++;
            deque[rear] = value;
        }
    }

    // Delete from front
    static void deleteFront() {
        if (front == -1) {
            System.out.println("Deque is empty");
        } 
        else {
            System.out.println("Deleted: " + deque[front]);

            if (front == rear) {
                front = rear = -1;
            } 
            else {
                front++;
            }
        }
    }

    // Delete from rear
    static void deleteRear() {
        if (front == -1) {
            System.out.println("Deque is empty");
        } 
        else {
            System.out.println("Deleted: " + deque[rear]);

            if (front == rear) {
                front = rear = -1;
            } 
            else {
                rear--;
            }
        }
    }

    // Display
    static void display() {
        if (front == -1) {
            System.out.println("Deque is empty");
        } 
        else {
            System.out.print("Deque: ");

            for (int i = front; i <= rear; i++) {
                System.out.print(deque[i] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        insertRear(20);
        insertRear(30);
        insertRear(10);

        display();

        insertFront(5);

        display();

        deleteFront();

        display();

        deleteRear();

        display();
    }
}