// Quadratic Probing is a technique in hashing that searches for an empty slot using quadratic increments.
// index = (key % size + i^2) % size


import java.util.*;

class HashingQuadraticProbing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = 10;
        int[] hash = new int[size];
        Arrays.fill(hash, -1);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int key = sc.nextInt();
            int index = key % size;
            int j = 0;

            while (j < size &&
                hash[(index + j*j) % size] != -1) {
                j++;
            }

            if (j < size)
                hash[(index + j*j) % size] = key;
            else
                System.out.println("Insertion failed: " + key);
        }

        System.out.println("Hash Table:");

        for (int i = 0; i < size; i++)
            System.out.println(i + " : " + hash[i]);
    }
}
