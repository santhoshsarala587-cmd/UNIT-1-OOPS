import java.util.*;

class LibraryRecord {
    String studentName;
    String bookTitle;
    int daysTaken;
    String readingStatus;

    LibraryRecord(String studentName, String bookTitle, int daysTaken, String readingStatus) {
        this.studentName = studentName;
        this.bookTitle = bookTitle;
        this.daysTaken = daysTaken;
        this.readingStatus = readingStatus;
    }

    void displayDetails() {
        System.out.println("Student Name  : " + studentName);
        System.out.println("Book Title    : " + bookTitle);
        System.out.println("Days Taken    : " + daysTaken);
        System.out.println("Status        : " + readingStatus);
    }

    void completedMessage() {
        System.out.println(" Book has been completed.");
    }

    void inProgressMessage() {
        System.out.println(" Book reading is still in progress.");
    }
}
