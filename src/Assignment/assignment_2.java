package Assignment;
import java.util.Stack;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class assignment_2 {

    // ================== Question 1: Reverse String using Stack ==================
    public static String reverseStringUsingStack(String input) {
        Stack<Character> stack = new Stack<>();
        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    // ================== Question 2: Sort Stack using another Stack ==================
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

    // ================== Question 3: Reverse Queue ==================
    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
        return queue;
    }

    // ================== Question 4: Priority Queue (Min-Heap) ==================
    public static class MinPriorityQueue {
        private PriorityQueue<Integer> pq;

        public MinPriorityQueue() {
            pq = new PriorityQueue<>();
        }

        public void enqueue(int value) {
            pq.offer(value);
        }

        public int dequeue() {
            if (pq.isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return pq.poll();
        }

        public int peek() {
            if (pq.isEmpty()) {
                throw new RuntimeException("Queue is empty");
            }
            return pq.peek();
        }

        public boolean isEmpty() {
            return pq.isEmpty();
        }
    }

    // ================== Question 5: Merge Two Sorted Queues ==================
    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new LinkedList<>();
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.offer(q1.poll());
            } else {
                merged.offer(q2.poll());
            }
        }
        while (!q1.isEmpty()) {
            merged.offer(q1.poll());
        }
        while (!q2.isEmpty()) {
            merged.offer(q2.poll());
        }
        return merged;
    }
    public static void main(String[] args) {
        System.out.println("=== Data Structure Assignment 2 - Implementation ===\n");

        // ================== Question 1: Reverse String using Stack ==================
        System.out.println("1. Testing reverseStringUsingStack:");
        String[] testStrings = {"Hello World!", "Java Programming", "12345", "A"};

        for (String str : testStrings) {
            String reversed = reverseStringUsingStack(str);
            System.out.println("   Original: \"" + str + "\"");
            System.out.println("   Reversed: \"" + reversed + "\"");
            System.out.println();
        }

        // ================== Question 2: Sort Stack using another Stack ==================
        System.out.println("2. Testing sortStack:");

        // Test Case 1
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(5);
        stack1.push(2);
        stack1.push(8);
        stack1.push(1);
        stack1.push(3);
        System.out.println("   Test 1 - Original stack: " + stack1);
        Stack<Integer> sorted1 = sortStack(stack1);
        System.out.println("            Sorted stack: " + sorted1);

        // Test Case 2
        Stack<Integer> stack2 = new Stack<>();
        stack2.push(34);
        stack2.push(3);
        stack2.push(31);
        stack2.push(98);
        stack2.push(92);
        stack2.push(23);
        System.out.println("   Test 2 - Original stack: " + stack2);
        Stack<Integer> sorted2 = sortStack(stack2);
        System.out.println("            Sorted stack: " + sorted2);
        System.out.println();

        // ================== Question 3: Reverse Queue ==================
        System.out.println("3. Testing reverseQueue:");

        // Test Case 1
        Queue<Integer> queue1 = new LinkedList<>();
        for (int i = 1; i <= 5; i++) queue1.offer(i);
        System.out.println("   Test 1 - Original queue: " + queue1);
        Queue<Integer> reversed1 = reverseQueue(new LinkedList<>(queue1));
        System.out.println("             Reversed queue: " + reversed1);

        // Test Case 2
        Queue<Integer> queue2 = new LinkedList<>();
        queue2.offer(10);
        queue2.offer(20);
        queue2.offer(30);
        queue2.offer(40);
        System.out.println("   Test 2 - Original queue: " + queue2);
        Queue<Integer> reversed2 = reverseQueue(new LinkedList<>(queue2));
        System.out.println("             Reversed queue: " + reversed2);
        System.out.println();

        // ================== Question 4: Priority Queue (Min-Heap) ==================
        System.out.println("4. Testing MinPriorityQueue:");

        MinPriorityQueue mpq = new MinPriorityQueue();

        // Enqueue test
        int[] values = {15, 8, 20, 3, 10, 5};
        System.out.print("   Enqueuing values: ");
        for (int val : values) {
            System.out.print(val + " ");
            mpq.enqueue(val);
        }
        System.out.println();

        // Dequeue test (should be in ascending order)
        System.out.print("   Dequeue order (smallest first): ");
        while (!mpq.isEmpty()) {
            System.out.print(mpq.dequeue() + " ");
        }
        System.out.println();

        // Test with empty queue
        MinPriorityQueue emptyQueue = new MinPriorityQueue();
        System.out.println("   Is empty queue empty? " + emptyQueue.isEmpty());
        System.out.println();

        // ================== Question 5: Merge Two Sorted Queues ==================
        System.out.println("5. Testing mergeSortedQueues:");

        // Test Case 1
        Queue<Integer> q1a = new LinkedList<>();
        Queue<Integer> q2a = new LinkedList<>();

        q1a.offer(1);
        q1a.offer(3);
        q1a.offer(5);
        q1a.offer(7);

        q2a.offer(2);
        q2a.offer(4);
        q2a.offer(6);
        q2a.offer(8);

        System.out.println("   Test 1 - Queue 1: " + q1a);
        System.out.println("             Queue 2: " + q2a);
        Queue<Integer> merged1 = mergeSortedQueues(new LinkedList<>(q1a), new LinkedList<>(q2a));
        System.out.println("             Merged: " + merged1);

        // Test Case 2 (different sizes)
        Queue<Integer> q1b = new LinkedList<>();
        Queue<Integer> q2b = new LinkedList<>();

        q1b.offer(10);
        q1b.offer(20);
        q1b.offer(30);

        q2b.offer(5);
        q2b.offer(15);
        q2b.offer(25);
        q2b.offer(35);
        q2b.offer(45);

        System.out.println("   Test 2 - Queue 1: " + q1b);
        System.out.println("             Queue 2: " + q2b);
        Queue<Integer> merged2 = mergeSortedQueues(new LinkedList<>(q1b), new LinkedList<>(q2b));
        System.out.println("             Merged: " + merged2);

        // Test Case 3 (one empty queue)
        Queue<Integer> q1c = new LinkedList<>();
        Queue<Integer> q2c = new LinkedList<>();

        q1c.offer(100);
        q1c.offer(200);
        q1c.offer(300);

        System.out.println("   Test 3 - Queue 1: " + q1c);
        System.out.println("             Queue 2: " + q2c + " (empty)");
        Queue<Integer> merged3 = mergeSortedQueues(new LinkedList<>(q1c), new LinkedList<>(q2c));
        System.out.println("             Merged: " + merged3);

        System.out.println("\n=== All Assignment 2 tests completed successfully! ===");
    }

    // Helper method for printing stack contents
    public static void printStack(Stack<Integer> stack) {
        System.out.println(stack.toString());
    }

}