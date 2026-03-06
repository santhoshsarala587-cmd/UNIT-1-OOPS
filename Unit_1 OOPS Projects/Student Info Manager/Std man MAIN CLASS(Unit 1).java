public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        StudentInfo[] students = new StudentInfo[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Student ID   : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name         : ");
            String name = sc.nextLine();

            System.out.print("Department   : ");
            String department = sc.nextLine();

            System.out.print("Year         : ");
            int year = sc.nextInt();
            sc.nextLine();

            System.out.print("Is Present (yes/no): ");
            boolean present = sc.nextLine().equalsIgnoreCase("yes");

            String mood = "-";
            if (present) {
                System.out.print("Mood (Happy/Normal/Tired): ");
                mood = sc.nextLine();
            }

            students[i] = new StudentInfo(
                    id, name, department, year, present, mood
            );
        }

        System.out.println("\n=========== STUDENT INFORMATION ===========");
        for (StudentInfo s : students) {
            s.display();
            System.out.println("------------------------------------------");
        }

    }
}
