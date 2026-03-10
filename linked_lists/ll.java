package java_advanced.linked_lists;

class Node {
    int value;
    Node next;

    Node(int value) {
        this.value = value;
        this.next = null;
    }
}

public class ll {
    static Node head;

    static void insertAtStart(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            return;
        }

        Node curr = head;
        head = newNode;
        head.next = curr;
        return;
    }

    static void insertAtEnd(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            return;
        }

        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
        return;
    }

    static void printLinkedList() {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.value + " --> ");
            curr = curr.next;
        }
        System.out.print(" null ");
    }

    public static void main(String[] args) {
        // ll obj = new ll();

        ll.insertAtStart(45);
        ll.insertAtEnd(67);
        ll.printLinkedList();
    }

}
