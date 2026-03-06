import java.util.*;


class StudentInfo {
    int id;
    String name;
    String department;
    int year;
    boolean present;
    String mood;


    StudentInfo(int id, String name, String department,
                int year, boolean present, String mood) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.year = year;
        this.present = present;
        this.mood = mood;
    }

 
    void display() {
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Department   : " + department);
        System.out.println("Year         : " + year);
        System.out.println("Attendance   : " + (present ? "Present" : "Absent"));

        if (present) {
            System.out.println("Mood         : " + mood);
        }
    }
}
