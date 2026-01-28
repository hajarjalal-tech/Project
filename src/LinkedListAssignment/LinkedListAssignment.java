package LinkedListAssignment;
import java.util.*;

public class LinkedListAssignment {
    // =========================================================
    // 1) DOUBLY LINKED LIST (DLL)
    // =========================================================
    static class DoublyLinkedList {
        class Node {
            int data;
            Node prev, next;
            Node(int data) { this.data = data; }
        }

        private Node head, tail;
        private int size = 0;

        // ---------- Operations ----------
        public boolean isEmpty() { return size == 0; }
        public int getSize() { return size; }

        public void insertAtBeginning(int data) {
            Node n = new Node(data);
            if (isEmpty()) {
                head = tail = n;
            } else {
                n.next = head;
                head.prev = n;
                head = n;
            }
            size++;
        }

        public void insertAtEnd(int data) {
            Node n = new Node(data);
            if (isEmpty()) {
                head = tail = n;
            } else {
                tail.next = n;
                n.prev = tail;
                tail = n;
            }
            size++;
        }

        public boolean insertAtPosition(int pos, int data) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { insertAtBeginning(data); return true; }
            if (pos == size + 1) { insertAtEnd(data); return true; }

            Node cur = getNodeAt(pos);
            Node n = new Node(data);

            Node p = cur.prev;
            p.next = n;
            n.prev = p;
            n.next = cur;
            cur.prev = n;

            size++;
            return true;
        }

        public Integer deleteFromBeginning() {
            if (isEmpty()) return null;
            int val = head.data;

            if (size == 1) {
                head = tail = null;
            } else {
                head = head.next;
                head.prev = null;
            }
            size--;
            return val;
        }

        public Integer deleteFromEnd() {
            if (isEmpty()) return null;
            int val = tail.data;

            if (size == 1) {
                head = tail = null;
            } else {
                tail = tail.prev;
                tail.next = null;
            }
            size--;
            return val;
        }

        public boolean deleteFromPosition(int pos) {
            if (pos < 1 || pos > size) return false;
            if (pos == 1) { deleteFromBeginning(); return true; }
            if (pos == size) { deleteFromEnd(); return true; }

            Node cur = getNodeAt(pos);
            cur.prev.next = cur.next;
            cur.next.prev = cur.prev;
            size--;
            return true;
        }

        public boolean search(int key) {
            return searchPosition(key) != -1;
        }

        public int searchPosition(int key) {
            Node cur = head;
            int pos = 1;
            while (cur != null) {
                if (cur.data == key) return pos;
                cur = cur.next;
                pos++;
            }
            return -1;
        }

        public void displayForward() {
            Node cur = head;
            System.out.print("DLL Forward: ");
            while (cur != null) {
                System.out.print(cur.data + " ");
                cur = cur.next;
            }
            System.out.println();
        }

        public void displayBackward() {
            Node cur = tail;
            System.out.print("DLL Backward: ");
            while (cur != null) {
                System.out.print(cur.data + " ");
                cur = cur.prev;
            }
            System.out.println();
        }

        public void reverse() {
            Node cur = head;
            Node temp = null;
            while (cur != null) {
                temp = cur.prev;
                cur.prev = cur.next;
                cur.next = temp;
                cur = cur.prev;
            }
            temp = head;
            head = tail;
            tail = temp;
        }

        public void clear() {
            head = tail = null;
            size = 0;
        }

        // helper: position starts from 1
        private Node getNodeAt(int pos) {
            if (pos <= size / 2) {
                Node cur = head;
                for (int i = 1; i < pos; i++) cur = cur.next;
                return cur;
            } else {
                Node cur = tail;
                for (int i = size; i > pos; i--) cur = cur.prev;
                return cur;
            }
        }
    }


    // =========================================================
    // 2) CIRCULAR DOUBLY LINKED LIST (CDLL)
    // =========================================================
    static class CircularDoublyLinkedList {
        class Node {
            int data;
            Node prev, next;
            Node(int data) { this.data = data; }
        }

        private Node head; // head.prev = tail , tail.next = head
        private int size = 0;

        public boolean isEmpty() { return size == 0; }
        public int getSize() { return size; }

        public void insertAtBeginning(int data) {
            Node n = new Node(data);
            if (isEmpty()) {
                head = n;
                n.next = n.prev = n;
            } else {
                Node tail = head.prev;

                n.next = head;
                n.prev = tail;
                tail.next = n;
                head.prev = n;
                head = n;
            }
            size++;
        }

        public void insertAtEnd(int data) {
            if (isEmpty()) { insertAtBeginning(data); return; }
            Node n = new Node(data);
            Node tail = head.prev;

            n.next = head;
            n.prev = tail;
            tail.next = n;
            head.prev = n;

            size++;
        }

        public boolean insertAtPosition(int pos, int data) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { insertAtBeginning(data); return true; }
            if (pos == size + 1) { insertAtEnd(data); return true; }

            Node cur = getNodeAt(pos);
            Node n = new Node(data);

            Node p = cur.prev;
            p.next = n;
            n.prev = p;
            n.next = cur;
            cur.prev = n;

            size++;
            return true;
        }

        public Integer deleteFromBeginning() {
            if (isEmpty()) return null;
            int val = head.data;

            if (size == 1) {
                head = null;
            } else {
                Node tail = head.prev;
                head = head.next;
                head.prev = tail;
                tail.next = head;
            }
            size--;
            return val;
        }

        public Integer deleteFromEnd() {
            if (isEmpty()) return null;
            if (size == 1) return deleteFromBeginning();

            Node tail = head.prev;
            int val = tail.data;

            Node newTail = tail.prev;
            newTail.next = head;
            head.prev = newTail;

            size--;
            return val;
        }

        public boolean deleteFromPosition(int pos) {
            if (pos < 1 || pos > size) return false;
            if (pos == 1) { deleteFromBeginning(); return true; }
            if (pos == size) { deleteFromEnd(); return true; }

            Node cur = getNodeAt(pos);
            cur.prev.next = cur.next;
            cur.next.prev = cur.prev;
            size--;
            return true;
        }

        public boolean search(int key) { return searchPosition(key) != -1; }

        public int searchPosition(int key) {
            if (isEmpty()) return -1;
            Node cur = head;
            for (int pos = 1; pos <= size; pos++) {
                if (cur.data == key) return pos;
                cur = cur.next;
            }
            return -1;
        }

        public void displayForward() {
            System.out.print("CDLL Forward: ");
            if (!isEmpty()) {
                Node cur = head;
                for (int i = 0; i < size; i++) {
                    System.out.print(cur.data + " ");
                    cur = cur.next;
                }
            }
            System.out.println();
        }

        public void displayBackward() {
            System.out.print("CDLL Backward: ");
            if (!isEmpty()) {
                Node cur = head.prev; // tail
                for (int i = 0; i < size; i++) {
                    System.out.print(cur.data + " ");
                    cur = cur.prev;
                }
            }
            System.out.println();
        }

        public void clear() {
            head = null;
            size = 0;
        }

        private Node getNodeAt(int pos) {
            if (pos <= size / 2) {
                Node cur = head;
                for (int i = 1; i < pos; i++) cur = cur.next;
                return cur;
            } else {
                Node cur = head.prev; // tail
                for (int i = size; i > pos; i--) cur = cur.prev;
                return cur;
            }
        }
    }


    // =========================================================
    // 3) CIRCULAR SINGLY LINKED LIST (CSLL)
    // =========================================================
    static class CircularLinkedList {
        class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; }
        }

        private Node tail; // tail.next = head
        private int size = 0;

        public boolean isEmpty() { return size == 0; }
        public int getSize() { return size; }

        private Node head() { return isEmpty() ? null : tail.next; }

        public void insertAtBeginning(int data) {
            Node n = new Node(data);
            if (isEmpty()) {
                tail = n;
                n.next = n;
            } else {
                n.next = tail.next;
                tail.next = n;
            }
            size++;
        }

        public void insertAtEnd(int data) {
            insertAtBeginning(data);
            tail = tail.next;
        }

        public boolean insertAtPosition(int pos, int data) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { insertAtBeginning(data); return true; }
            if (pos == size + 1) { insertAtEnd(data); return true; }

            Node prev = getNodeAt(pos - 1);
            Node n = new Node(data);
            n.next = prev.next;
            prev.next = n;
            size++;
            return true;
        }

        public Integer deleteFromBeginning() {
            if (isEmpty()) return null;
            Node h = tail.next;
            int val = h.data;

            if (size == 1) {
                tail = null;
            } else {
                tail.next = h.next;
            }
            size--;
            return val;
        }

        public Integer deleteFromEnd() {
            if (isEmpty()) return null;
            if (size == 1) return deleteFromBeginning();

            Node prevToTail = getNodeAt(size - 1); // pos=size-1
            int val = tail.data;

            prevToTail.next = tail.next;
            tail = prevToTail;

            size--;
            return val;
        }

        public boolean deleteFromPosition(int pos) {
            if (pos < 1 || pos > size) return false;
            if (pos == 1) { deleteFromBeginning(); return true; }
            if (pos == size) { deleteFromEnd(); return true; }

            Node prev = getNodeAt(pos - 1);
            prev.next = prev.next.next;
            size--;
            return true;
        }

        public boolean search(int key) { return searchPosition(key) != -1; }

        public int searchPosition(int key) {
            if (isEmpty()) return -1;
            Node cur = tail.next;
            for (int pos = 1; pos <= size; pos++) {
                if (cur.data == key) return pos;
                cur = cur.next;
            }
            return -1;
        }

        public void display() {
            System.out.print("CSLL: ");
            if (!isEmpty()) {
                Node cur = tail.next;
                for (int i = 0; i < size; i++) {
                    System.out.print(cur.data + " ");
                    cur = cur.next;
                }
            }
            System.out.println();
        }

        private Node getNodeAt(int pos) { // pos starts from 1
            Node cur = tail.next;
            for (int i = 1; i < pos; i++) cur = cur.next;
            return cur;
        }
    }


    // =========================================================
    // 4) INFIX -> POSTFIX using STACK
    // =========================================================
    static class InfixPostfix {

        private static boolean isOperator(char c) {
            return c=='+' || c=='-' || c=='*' || c=='/' || c=='^';
        }
        private static int precedence(char op) {
            switch (op) {
                case '^': return 3;
                case '*':
                case '/': return 2;
                case '+':
                case '-': return 1;
                default: return 0;
            }
        }
        private static boolean rightAssociative(char op) { return op=='^'; }

        // Supports multi-digit numbers and spaces
        public static String infixToPostfix(String infix) {
            Stack<Character> st = new Stack<>();
            StringBuilder out = new StringBuilder();

            int i = 0;
            while (i < infix.length()) {
                char c = infix.charAt(i);

                if (Character.isWhitespace(c)) { i++; continue; }

                if (Character.isDigit(c)) {
                    int j = i;
                    while (j < infix.length() && Character.isDigit(infix.charAt(j))) j++;
                    out.append(infix, i, j).append(' ');
                    i = j;
                    continue;
                }

                if (Character.isLetter(c)) {
                    out.append(c).append(' ');
                    i++;
                    continue;
                }

                if (c == '(') {
                    st.push(c);
                    i++;
                    continue;
                }

                if (c == ')') {
                    while (!st.isEmpty() && st.peek() != '(') {
                        out.append(st.pop()).append(' ');
                    }
                    if (st.isEmpty()) throw new IllegalArgumentException("Mismatched parentheses");
                    st.pop();
                    i++;
                    continue;
                }

                if (isOperator(c)) {
                    while (!st.isEmpty() && isOperator(st.peek())) {
                        char top = st.peek();
                        int pt = precedence(top);
                        int pc = precedence(c);

                        boolean pop =
                                (!rightAssociative(c) && pt >= pc) ||
                                        ( rightAssociative(c) && pt >  pc);

                        if (pop) out.append(st.pop()).append(' ');
                        else break;
                    }
                    st.push(c);
                    i++;
                    continue;
                }

                throw new IllegalArgumentException("Invalid char: " + c);
            }

            while (!st.isEmpty()) {
                char x = st.pop();
                if (x == '(') throw new IllegalArgumentException("Mismatched parentheses");
                out.append(x).append(' ');
            }

            return out.toString().trim();
        }

        // =========================================================
        // 5) POSTFIX EVALUATION
        // =========================================================
        public static int postfixEvaluation(String postfix) {
            Stack<Integer> st = new Stack<>();
            String[] tokens = postfix.trim().split("\\s+");

            for (String tok : tokens) {
                if (tok.matches("-?\\d+")) {
                    st.push(Integer.parseInt(tok));
                } else if (tok.length() == 1 && isOperator(tok.charAt(0))) {
                    if (st.size() < 2) throw new IllegalArgumentException("Invalid postfix");
                    int b = st.pop();
                    int a = st.pop();
                    char op = tok.charAt(0);

                    int res;
                    switch (op) {
                        case '+': res = a + b; break;
                        case '-': res = a - b; break;
                        case '*': res = a * b; break;
                        case '/':
                            if (b == 0) throw new ArithmeticException("Division by zero");
                            res = a / b; break;
                        case '^': res = (int)Math.pow(a, b); break;
                        default: throw new IllegalArgumentException("Unknown op");
                    }
                    st.push(res);
                } else {
                    throw new IllegalArgumentException("Invalid token: " + tok);
                }
            }

            if (st.size() != 1) throw new IllegalArgumentException("Invalid postfix");
            return st.pop();
        }
    }


    // =========================================================
    // MAIN (Testing)
    // =========================================================
    public static void main(String[] args) {

        // DLL test
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertAtBeginning(2);
        dll.insertAtBeginning(1);
        dll.insertAtEnd(3);
        dll.insertAtEnd(4);
        dll.displayForward();
        dll.displayBackward();
        dll.insertAtPosition(3, 99);
        dll.displayForward();
        dll.deleteFromPosition(2);
        dll.displayForward();
        System.out.println("Search 99 pos: " + dll.searchPosition(99));
        System.out.println("DLL Size: " + dll.getSize());

        // CDLL test
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList();
        cdll.insertAtEnd(10);
        cdll.insertAtEnd(20);
        cdll.insertAtEnd(30);
        cdll.displayForward();
        cdll.displayBackward();
        cdll.insertAtBeginning(5);
        cdll.displayForward();
        cdll.deleteFromEnd();
        cdll.displayForward();

        // CSLL test
        CircularLinkedList csll = new CircularLinkedList();
        csll.insertAtEnd(7);
        csll.insertAtEnd(8);
        csll.insertAtBeginning(6);
        csll.display();
        csll.deleteFromBeginning();
        csll.display();

        // Infix->Postfix + Eval
        String infix = "12 + (3 * 4) - 5";
        String postfix = InfixPostfix.infixToPostfix(infix);
        int result = InfixPostfix.postfixEvaluation(postfix);

        System.out.println("Infix   : " + infix);
        System.out.println("Postfix : " + postfix);
        System.out.println("Result  : " + result);
    }
}