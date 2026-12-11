import java.util.Scanner;

public class q1 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        // Build the doubly linked list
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

        // Print head to tail using next
        System.out.print("Head to Tail: ");
        for (Node curr = head; curr != null; curr = curr.next) {
            System.out.print(curr.data + " ");
        }
        System.out.println();

        // Print tail to head using prev
        System.out.print("Tail to Head: ");
        for (Node curr = tail; curr != null; curr = curr.prev) {
            System.out.print(curr.data + " ");
        }
        System.out.println();

        sc.close();
    }
}