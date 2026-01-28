package Assignment;
import java.util.*;

public class assignment_1 {

    // ================== Question 2: Clone Array ==================
    public static int[] cloneArray(int[] original) {
        int[] cloned = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            cloned[i] = original[i];
        }
        return cloned;
    }

    // ================== Question 4: Reverse Array ==================
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // ================== Question 6: Rotate Linked List Right by k ==================
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }

    public static Node rotateRight(Node head, int k) {
        if (head == null || k == 0) return head;

        int length = 1;
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;
        if (k == 0) return head;

        Node newTail = head;
        for (int i = 1; i < length - k; i++) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;
        newTail.next = null;
        tail.next = head;
        return newHead;
    }

    // ================== Question 8: Search in Singly Linked List ==================
    public static int searchInSinglyLinkedList(Node head, int target) {
        Node current = head;
        int position = 0;
        while (current != null) {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }

    // ================== Question 10: Find Index in Linked List ==================
    public static int findIndexInLinkedList(Node head, int value) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data == value) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    // ================== Question 12: Remove Duplicates from Doubly Linked List ==================
    static class DoublyNode {
        int data;
        DoublyNode next, prev;
        DoublyNode(int d) {
            data = d;
            next = prev = null;
        }
    }

    public static DoublyNode removeDuplicatesFromDoublyLinkedList(DoublyNode head) {
        if (head == null) return null;
        DoublyNode current = head;
        while (current != null) {
            DoublyNode runner = current.next;
            while (runner != null) {
                if (runner.data == current.data) {
                    if (runner.next != null) runner.next.prev = runner.prev;
                    if (runner.prev != null) runner.prev.next = runner.next;
                }
                runner = runner.next;
            }
            current = current.next;
        }
        return head;
    }

    // ================== Question 14: Search in Doubly Linked List ==================
    public static int searchInDoublyLinkedList(DoublyNode head, int target) {
        DoublyNode current = head;
        int position = 0;
        while (current != null) {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }

    // ================== Question 16: Delete from Specific Position in Circular Linked List ==================
    static class CircularNode {
        int data;
        CircularNode next;
        CircularNode(int d) {
            data = d;
            next = null;
        }
    }

    public static CircularNode deleteFromCircularLinkedList(CircularNode head, int position) {
        if (head == null) return null;

        if (position == 0) {
            if (head.next == head) {
                return null;
            }
            CircularNode last = head;
            while (last.next != head) {
                last = last.next;
            }
            last.next = head.next;
            return head.next;
        }

        CircularNode current = head;
        for (int i = 0; i < position - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
        return head;
    }

    // ================== Question 18: Split Circular Linked List into Two Halves ==================
    public static CircularNode[] splitCircularLinkedList(CircularNode head) {
        CircularNode[] halves = new CircularNode[2];
        if (head == null) {
            halves[0] = halves[1] = null;
            return halves;
        }

        CircularNode slow = head;
        CircularNode fast = head;

        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        halves[0] = head;
        halves[1] = slow.next;
        slow.next = head;

        if (fast.next == head) {
            fast.next = halves[1];
        } else {
            fast.next.next = halves[1];
        }

        return halves;
    }

    // ================== Main Method for Testing ==================

    public static void main(String[] args) {


        // Test Question 2: Clone Array
        System.out.println("1. Testing cloneArray:");
        int[] originalArray = {1, 2, 3, 4, 5};
        int[] clonedArray = cloneArray(originalArray);
        System.out.println("   Original array: " + Arrays.toString(originalArray));
        System.out.println("   Cloned array: " + Arrays.toString(clonedArray));
        System.out.println();

        // Test Question 4: Reverse Array
        System.out.println("2. Testing reverseArray:");
        int[] arrayToReverse = {10, 20, 30, 40, 50};
        System.out.println("   Before reverse: " + Arrays.toString(arrayToReverse));
        reverseArray(arrayToReverse);
        System.out.println("   After reverse: " + Arrays.toString(arrayToReverse));
        System.out.println();

        // Test Question 6: Rotate Linked List
        System.out.println("3. Testing rotateRight (k=2):");
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.print("   Original list: ");
        printLinkedList(head);

        Node rotatedHead = rotateRight(head, 2);
        System.out.print("   After rotating right by 2: ");
        printLinkedList(rotatedHead);
        System.out.println();

        // Test Question 8: Search in Singly Linked List
        System.out.println("4. Testing searchInSinglyLinkedList:");
        System.out.print("   Searching for 3 in list: ");
        printLinkedList(rotatedHead);
        int position = searchInSinglyLinkedList(rotatedHead, 3);
        System.out.println("   Position of 3: " + position);
        System.out.println("   Searching for 10 (not in list): " + searchInSinglyLinkedList(rotatedHead, 10));
        System.out.println();

        // Test Question 10: Find Index in Linked List
        System.out.println("5. Testing findIndexInLinkedList:");
        System.out.print("   In list: ");
        printLinkedList(rotatedHead);
        System.out.println("   Index of 4: " + findIndexInLinkedList(rotatedHead, 4));
        System.out.println("   Index of 99 (not found): " + findIndexInLinkedList(rotatedHead, 99));
        System.out.println();

        // Test Question 12: Remove Duplicates from Doubly Linked List
        System.out.println("6. Testing removeDuplicatesFromDoublyLinkedList:");
        DoublyNode dHead = new DoublyNode(1);
        dHead.next = new DoublyNode(2);
        dHead.next.prev = dHead;
        dHead.next.next = new DoublyNode(1);
        dHead.next.next.prev = dHead.next;
        dHead.next.next.next = new DoublyNode(3);
        dHead.next.next.next.prev = dHead.next.next;
        dHead.next.next.next.next = new DoublyNode(2);
        dHead.next.next.next.next.prev = dHead.next.next.next;

        System.out.print("   Original doubly list: ");
        printDoublyLinkedList(dHead);

        DoublyNode cleanedHead = removeDuplicatesFromDoublyLinkedList(dHead);
        System.out.print("   After removing duplicates: ");
        printDoublyLinkedList(cleanedHead);
        System.out.println();

        // Test Question 14: Search in Doubly Linked List
        System.out.println("7. Testing searchInDoublyLinkedList:");
        System.out.print("   In doubly list: ");
        printDoublyLinkedList(cleanedHead);
        System.out.println("   Position of 3: " + searchInDoublyLinkedList(cleanedHead, 3));
        System.out.println("   Position of 5 (not found): " + searchInDoublyLinkedList(cleanedHead, 5));
        System.out.println();

        // Test Question 16: Delete from Circular Linked List
        System.out.println("8. Testing deleteFromCircularLinkedList (position 1):");
        CircularNode cHead = new CircularNode(1);
        CircularNode node2 = new CircularNode(2);
        CircularNode node3 = new CircularNode(3);
        CircularNode node4 = new CircularNode(4);

        cHead.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = cHead; // Make it circular

        System.out.print("   Original circular list: ");
        printCircularLinkedList(cHead);

        CircularNode newCircularHead = deleteFromCircularLinkedList(cHead, 1);
        System.out.print("   After deleting position 1: ");
        printCircularLinkedList(newCircularHead);
        System.out.println();

        // Test Question 18: Split Circular Linked List
        System.out.println("9. Testing splitCircularLinkedList:");
        CircularNode splitHead = new CircularNode(1);
        CircularNode s2 = new CircularNode(2);
        CircularNode s3 = new CircularNode(3);
        CircularNode s4 = new CircularNode(4);
        CircularNode s5 = new CircularNode(5);

        splitHead.next = s2;
        s2.next = s3;
        s3.next = s4;
        s4.next = s5;
        s5.next = splitHead;

        System.out.print("   Original circular list: ");
        printCircularLinkedList(splitHead);

        CircularNode[] halves = splitCircularLinkedList(splitHead);
        System.out.print("   First half: ");
        printCircularLinkedList(halves[0]);
        System.out.print("   Second half: ");
        printCircularLinkedList(halves[1]);

        System.out.println("\n=== Assignment 2 Implementation ===\n");

        // Test Question 1: Reverse String using Stack
        System.out.println("1. Testing reverseStringUsingStack:");
        String testStr = "Hello Java!";
        String reversed = reverseStringUsingStack(testStr);
        System.out.println("   Original: \"" + testStr + "\"");
        System.out.println("   Reversed: \"" + reversed + "\"");
        System.out.println();

        // Test Question 2: Sort Stack
        System.out.println("2. Testing sortStack:");
        Stack<Integer> stack = new Stack<>();
        stack.push(34);
        stack.push(3);
        stack.push(31);
        stack.push(98);
        stack.push(92);
        stack.push(23);
        System.out.println("   Original stack: " + stack);
        Stack<Integer> sorted = sortStack(stack);
        System.out.println("   Sorted stack: " + sorted);
        System.out.println();

        // Test Question 3: Reverse Queue
        System.out.println("3. Testing reverseQueue:");
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= 5; i++) queue.offer(i);
        System.out.println("   Original queue: " + queue);
        Queue<Integer> reversedQueue = reverseQueue(queue);
        System.out.println("   Reversed queue: " + reversedQueue);
        System.out.println();

        // Test Question 4: Priority Queue
        System.out.println("4. Testing MinPriorityQueue:");
        assignment_2.MinPriorityQueue mpq = new assignment_2.MinPriorityQueue();
        int[] values = {15, 8, 20, 3, 10};
        System.out.print("   Enqueuing: ");
        for (int val : values) {
            System.out.print(val + " ");
            mpq.enqueue(val);
        }
        System.out.println("\n   Dequeue order (smallest first): ");
        while (!mpq.isEmpty()) {
            System.out.print(mpq.dequeue() + " ");
        }
        System.out.println("\n");

        // Test Question 5: Merge Two Sorted Queues
        System.out.println("5. Testing mergeSortedQueues:");
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();
        for (int i = 1; i <= 10; i += 2) q1.offer(i);  // 1,3,5,7,9
        for (int i = 2; i <= 10; i += 2) q2.offer(i);  // 2,4,6,8,10

        System.out.println("   Queue 1: " + q1);
        System.out.println("   Queue 2: " + q2);
        Queue<Integer> merged = mergeSortedQueues(new LinkedList<>(q1), new LinkedList<>(q2));
        System.out.println("   Merged sorted queue: " + merged);

        System.out.println("\n=== All tests completed successfully! ===");
    }

    // Helper methods for printing linked lists
    private static void printLinkedList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    private static void printDoublyLinkedList(DoublyNode head) {
        DoublyNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println();
    }

    private static void printCircularLinkedList(CircularNode head) {
        if (head == null) {
            System.out.println("Empty list");
            return;
        }
        CircularNode current = head;
        int count = 0;
        do {
            System.out.print(current.data);
            current = current.next;
            if (current != head) System.out.print(" -> ");
            count++;
            if (count > 10) break; // Safety break for circular lists
        } while (current != head);
        System.out.println();
    }

    // Assignment 2 methods (you need to include these in your class)
    public static String reverseStringUsingStack(String input) {
        Stack<Character> stack = new Stack<>();
        for (char ch : input.toCharArray()) stack.push(ch);
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) reversed.append(stack.pop());
        return reversed.toString();
    }

    public static Stack<Integer> sortStack(Stack<Integer> original) {
        Stack<Integer> tempStack = new Stack<>();
        while (!original.isEmpty()) {
            int temp = original.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > temp) {
                original.push(tempStack.pop());
            }
            tempStack.push(temp);
        }
        return tempStack;
    }

    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) stack.push(queue.poll());
        while (!stack.isEmpty()) queue.offer(stack.pop());
        return queue;
    }

    static class MinPriorityQueue {
        private PriorityQueue<Integer> pq = new PriorityQueue<>();
        public void enqueue(int value) { pq.offer(value); }
        public int dequeue() { return pq.poll(); }
        public boolean isEmpty() { return pq.isEmpty(); }
    }

    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new LinkedList<>();
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) merged.offer(q1.poll());
            else merged.offer(q2.poll());
        }
        while (!q1.isEmpty()) merged.offer(q1.poll());
        while (!q2.isEmpty()) merged.offer(q2.poll());
        return merged;
    }
}

