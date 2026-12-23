// Note: -1 indicates that the table is empty.

import java.util.*;

class HashingLinearProbing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] hash = new int[10];
        Arrays.fill(hash, -1);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int key = sc.nextInt();
            int index = key % 10;

            while (hash[index] != -1) {
                index = (index + 1) % 10;
            }

            hash[index] = key;
        }

        System.out.println("Hash Table:");

        for (int i = 0; i < 10; i++) {
            System.out.println(i + " : " + hash[i]);
        }
    }
}
