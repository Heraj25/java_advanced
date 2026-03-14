package java_advanced.linked_lists;

// package java_advanced.linked_lists;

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

    static void deleteStart() {
        if (head == null) {
            System.out.println("Empty Linked List");
            return;
        }

        if (head.next == null) {
            head = head.next;
            System.out.println("The Linked List has been emptied");
            return;
        }

        head = head.next;
        return;
    }

    static void deleteTail() {
        if (head == null) {
            System.out.println("Empty Linked List");
            return;
        }

        if (head.next == null) {
            head = head.next;
            System.out.println("The Linked List has been emptied");
            return;
        }

        Node prevNode = head;
        Node currNode = prevNode.next;

        while (currNode.next != null) {
            prevNode = prevNode.next;
            currNode = currNode.next;
        }

        prevNode.next = null;
        return;
    }

    static int lenOfLinkedList() {
        Node currNode = head;

        if (currNode == null) {
            System.out.println("Empty Linked List Length: 0");
            return 0;
        }
        int count = 0;

        while (currNode != null) {
            count++;
            currNode = currNode.next;
        }
        return count;
    }

    static void printLinkedList() {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.value + " --> ");
            curr = curr.next;
        }
        System.out.println(" null ");
    }

    public static void main(String[] args) {
        // ll obj = new ll();

        ll.insertAtStart(45);
        ll.insertAtEnd(67);
        ll.printLinkedList();
        System.out.println("Length of the linked list: " + ll.lenOfLinkedList());

        ll.deleteStart();
        ll.insertAtEnd(56);
        ll.insertAtStart(78);
        ll.printLinkedList();
        System.out.println("Length of the linked list: " + ll.lenOfLinkedList());
        ll.deleteStart();
        ll.deleteStart();
        ll.deleteStart();
        ;
        System.out.println("Length of the linked list: " + ll.lenOfLinkedList());
    }

}
