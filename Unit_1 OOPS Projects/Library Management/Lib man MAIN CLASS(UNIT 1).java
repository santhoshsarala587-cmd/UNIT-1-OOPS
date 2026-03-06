public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of library records: ");
        int n = s.nextInt();
        s.nextLine();
        LibraryRecord[] records = new LibraryRecord[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nLibrary Record " + (i + 1));
            System.out.print("Student Name: ");
            String student = s.nextLine();
            System.out.print("Book Title: ");
            String book = s.nextLine();
            System.out.print("Days Taken: ");
            int days = s.nextInt();
            sc.nextLine();

            System.out.print("Status (Completed/InProgress): ");
            String status = s.nextLine();

            records[i] = new LibraryRecord(student, book, days, status);
        }

        System.out.println("\n-----------------------------");

        for (int i = 0; i < n; i++) {
            records[i].displayDetails();

            if (records[i].readingStatus.equalsIgnoreCase("completed")) {
                records[i].completedMessage();
            } else {
                records[i].inProgressMessage();
            }

            System.out.println("-----------------------------");
        }

 
    }
}
