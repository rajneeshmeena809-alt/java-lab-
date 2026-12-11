import java.util.Scanner;

public class q3 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Build the initial doubly linked list
        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Read value X and index P
        int x = sc.nextInt();
        int p = sc.nextInt();

        // Traverse to the node at index P
        Node curr = head;
        for (int i = 0; i < p; i++) {
            curr = curr.next;
        }

        // Insert newNode with value X after curr
        Node newNode = new Node(x);
        newNode.prev = curr;
        newNode.next = curr.next;

        if (curr.next != null) {
            curr.next.prev = newNode; // Link the next node back to newNode
        } else {
            tail = newNode;           // curr was the last node, so update tail
        }
        curr.next = newNode;

        // Print head to tail
        System.out.print("Head to Tail: ");
        for (Node temp = head; temp != null; temp = temp.next) {
            System.out.print(temp.data + " ");
        }
        System.out.println();

        // Print tail to head
        System.out.print("Tail to Head: ");
        for (Node temp = tail; temp != null; temp = temp.prev) {
            System.out.print(temp.data + " ");
        }
        System.out.println();

        sc.close();
    }
}