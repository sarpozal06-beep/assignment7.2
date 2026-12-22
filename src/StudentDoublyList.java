public class StudentDoublyList {
    private class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.getStudentId() == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student == null) {
            return false;
        }

        student.setGrade(newGrade);
        return true;
    }

    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.getStudentId() != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current.prev == null) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current.next == null) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node nextNode = current.next;

            while (nextNode != null) {
                if (nextNode.data.getGrade() < minNode.data.getGrade()) {
                    minNode = nextNode;
                }
                nextNode = nextNode.next;
            }

            Student temp = current.data;
            current.data = minNode.data;
            minNode.data = temp;

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Node previous = current.prev;

            while (previous != null
                    && previous.data.getGrade() > current.data.getGrade()) {
                Student temp = previous.data;
                previous.data = current.data;
                current.data = temp;

                current = previous;
                previous = current.prev;
            }

            current = current.next;
        }
    }
}