public class StudentQueue {
    private class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Student student) {
        Node newNode = new Node(student);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        Student student = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return student;
    }

    public void display() {
        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
