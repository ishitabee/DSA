//An easy Ticket Booking System using Java's Queue interface.

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TicketBookingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Queue<String> ticketQueue = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n----- Ticket Booking System -----");
            System.out.println("1. Book Ticket");
            System.out.println("2. Serve Customer");
            System.out.println("3. Display Waiting Queue");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    ticketQueue.add(name);
                    System.out.println(name + " added to the booking queue.");
                    break;

                case 2:
                    if (ticketQueue.isEmpty()) {
                        System.out.println("No customers in the queue.");
                    } else {
                        System.out.println(ticketQueue.poll() + "'s ticket booked successfully.");
                    }
                    break;

                case 3:
                    if (ticketQueue.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Customers waiting:");
                        for (String customer : ticketQueue) {
                            System.out.println(customer);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}