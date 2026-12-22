public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student ali = new Student(24444001, "Ali", 0);
        Student ayse = new Student(24444002, "Ayse", 0);
        Student mehmet = new Student(24444003, "Mehmet", 0);
        Student zeynep = new Student(24444004, "Zeynep", 0);
        Student can = new Student(24444005, "Can", 0);

        Student[] students = {ali, ayse, mehmet, zeynep, can};

        for (Student student : students) {
            studentList.insertEnd(student);
            waitingQueue.enqueue(student);
        }

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");

        Student student = waitingQueue.dequeue();
        studentList.updateGrade(student.getStudentId(), 80);
        System.out.println("Ali graded: 80");

        student = waitingQueue.dequeue();
        studentList.updateGrade(student.getStudentId(), 95);
        System.out.println("Ayse graded: 95");

        student = waitingQueue.dequeue();
        studentList.updateGrade(student.getStudentId(), 65);
        System.out.println("Mehmet graded: 65");

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);

        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 not found.");
        }

        studentList.displayForward();

        studentList.selectionSort();
        System.out.println("\n--- Selection Sort Result ---");
        studentList.displayForward();

        studentList.insertionSort();
        System.out.println("\n--- Insertion Sort Result ---");
        studentList.displayForward();
    }
}