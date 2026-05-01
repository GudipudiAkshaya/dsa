class Inserttolinkedlist {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

        static class SingleLinkedList {
        Node head;

        // Insert at end
        void insert(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                return;
            }

            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        // Insert at beginning
        void insertAtBeginning(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        // Insert at specific position (0-based index)
        void insertAtPosition(int data, int index) {
            if (index < 0) {
                System.out.println("Invalid index");
                return;
            }

            Node newNode = new Node(data);

            if (index == 0) {
                newNode.next = head;
                head = newNode;
                return;
            }

            Node temp = head;
            for (int i = 0; i < index - 1; i++) {
                if (temp == null) {
                    System.out.println("Index out of range");
                    return;
                }
                temp = temp.next;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }

        // Delete at beginning
        void deleteAtBeginning() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            head = head.next;
        }

        // Delete at specific position (0-based index)
        void deleteAtPosition(int index) {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }

            if (index == 0) {
                head = head.next;
                return;
            }

            Node temp = head;
            for (int i = 0; i < index - 1; i++) {
                if (temp.next == null) {
                    System.out.println("Index out of range");
                    return;
                }
                temp = temp.next;
            }

            if (temp.next == null) {
                System.out.println("Index out of range");
                return;
            }

            temp.next = temp.next.next;
        }

        // Delete at end
        void deleteAtEnd() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }

            if (head.next == null) {
                head = null;
                return;
            }

            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }

        // Count nodes
        void count() {
            int count = 0;
            Node temp = head;

            while (temp != null) {
                count++;
                temp = temp.next;
            }

            System.out.println("Count = " + count);
        }

        // Search element
        void search(int ele) {
            Node temp = head;
            int pos = 0;

            while (temp != null) {
                if (temp.data == ele) {
                    System.out.println("Found at position " + pos);
                    return;
                }
                temp = temp.next;
                pos++;
            }

            System.out.println("Element not found");
        }

        // Sorted insert (ascending order)
        void sortedInsert(int ele) {
            Node newNode = new Node(ele);

            if (head == null || ele < head.data) {
                newNode.next = head;
                head = newNode;
                return;
            }

            Node temp = head;
            while (temp.next != null && temp.next.data < ele) {
                temp = temp.next;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }

        // Display list
        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }

            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        SingleLinkedList list = new SingleLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(50);

        list.insertAtBeginning(5);
        list.insertAtPosition(60, 3);
        list.insert(30);

        list.display();

        list.deleteAtEnd();
        list.deleteAtBeginning();
        list.deleteAtPosition(2);

        list.display();

        list.count();
        list.search(20);

        list.sortedInsert(25);
        list.display();
    }
}
