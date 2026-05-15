// The Interface
interface QueueADT {
    void enqueue(int element);
    int dequeue();
    boolean isEmpty();
    int size();
}

// The Node
class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

// The Implementation
class LinkedQueue implements QueueADT {
    private Node head, tail;
    private int count;

    public void enqueue(int element) {
        Node newNode = new Node(element);
        if (isEmpty()) head = tail = newNode;
        else { tail.next = newNode; tail = newNode; }
        count++;
    }

    public int dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue empty");
        int value = head.data;
        head = head.next;
        if (head == null) tail = null;
        count--;
        return value;
    }
    public boolean isEmpty() { return count == 0; }
    public int size() { return count; }
}

// The Main Method
public class ExerciseOne {
    public static void main(String[] args) {
        LinkedQueue q = new LinkedQueue();
        q.enqueue(10);
        q.enqueue(20);
        System.out.println("Dequeued: " + q.dequeue()); 
        System.out.println("Size: " + q.size());       
    }
}