import java.util.Scanner;

public class q2 {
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

        // Read X (insert at beginning) and Y (insert at end)
        int x = sc.nextInt();
        int y = sc.nextInt();

        // Insert X at the beginning
        Node newHead = new Node(x);
        if (head == null) {
            head = tail = newHead;
        } else {
            newHead.next = head;
            head.prev = newHead;
            head = newHead;
        }

        // Insert Y at the end
        Node newTail = new Node(y);
        if (tail == null) {
            head = tail = newTail;
        } else {
            newTail.prev = tail;
            tail.next = newTail;
            tail = newTail;
        }

        // Print head to tail
        System.out.print("Head to Tail: ");
        for (Node curr = head; curr != null; curr = curr.next) {
            System.out.print(curr.data + " ");
        }
        System.out.println();

        // Print tail to head
        System.out.print("Tail to Head: ");
        for (Node curr = tail; curr != null; curr = curr.prev) {
            System.out.print(curr.data + " ");
        }
        System.out.println();

        sc.close();
    }
}