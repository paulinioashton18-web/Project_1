import java.util.Scanner;

public class SIGMS {

    static Scanner sc = new Scanner(System.in);

    static final int MAX_STUDENTS = 20;
    static final int SUBJECTS = 8;

    static String[] studentIDs = new String[MAX_STUDENTS];
    static String[] studentNames = new String[MAX_STUDENTS];
    static String[] course = new String[MAX_STUDENTS];
    static int[] yearLevel = new int[MAX_STUDENTS];
    static double[][] grades = new double[MAX_STUDENTS][SUBJECTS];

    static int studentCount = 0;

    static final String FIXED_COURSE = "BSIT";
    static final int FIXED_YEAR = 1;

    static final String[] SUBJECT_CODES = {
        "ITC100", "ITC101", "PERDEV10", "MATH15",
        "NSTP1", "SPEAR1", "HUM10", "PHILO10"
    };

    public static void main(String[] args) {
        int choice;

        do {
            displayMenu();
            choice = getMenuChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    searchStudent();
                    break;
                case 3:
                    editStudentInfo();
                    break;
                case 4:
                    encodeGrades();
                    break;
                case 5:
                    computeGWA();
                    break;
                case 6:
                    displayAllStudents();
                    break;
                case 7:
                    System.out.println("Program exited successfully.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 7);
    }

    static void displayMenu() {
        System.out.println("\nSTUDENT INFORMATION AND GRADE MANAGEMENT SYSTEM");
        System.out.println("1. Add Student Record");
        System.out.println("2. Search Student by ID or Name");
        System.out.println("3. Edit Student Information");
        System.out.println("4. Encode Grades");
        System.out.println("5. Compute GWA");
        System.out.println("6. Display All Student Records");
        System.out.println("7. Exit Program");
        System.out.println();
        System.out.print("Enter Choice: ");
    }

    static int getMenuChoice() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void addStudent() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Student limit reached.");
            return;
        }

        sc.nextLine();

        String id;
        do {
            System.out.print("Enter Student ID: ");
            id = sc.nextLine();
        } while (!validateStudentID(id));

        String name;
        do {
            System.out.print("Enter Name: ");
            name = sc.nextLine();
        } while (!validateName(name));

        studentIDs[studentCount] = id;
        studentNames[studentCount] = normalizeName(name);
        course[studentCount] = FIXED_COURSE;
        yearLevel[studentCount] = FIXED_YEAR;

        for (int i = 0; i < SUBJECTS; i++) {
            grades[studentCount][i] = 0.0;
        }

        studentCount++;
        System.out.println("Student record added successfully.");
    }

    static void searchStudent() {
        sc.nextLine();
        System.out.print("Enter ID or Name to search: ");
        String query = sc.nextLine().toLowerCase().trim();

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {
            if (studentIDs[i].toLowerCase().contains(query) ||
                studentNames[i].toLowerCase().contains(query)) {

                displayStudent(i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching student found.");
        }
    }

    static void editStudentInfo() {
        sc.nextLine();
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        int index = findStudentByID(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("1. Edit Name");
        System.out.println("2. Remove Student");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter new name: ");
            String name = sc.nextLine();
            if (validateName(name)) {
                studentNames[index] = normalizeName(name);
                System.out.println("Name updated.");
            }
        } else if (choice == 2) {
            for (int i = index; i < studentCount - 1; i++) {
                studentIDs[i] = studentIDs[i + 1];
                studentNames[i] = studentNames[i + 1];
                course[i] = course[i + 1];
                yearLevel[i] = yearLevel[i + 1];
                grades[i] = grades[i + 1];
            }
            studentCount--;
            System.out.println("Student removed.");
        }
    }

    static void encodeGrades() {
        sc.nextLine();
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        int index = findStudentByID(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        for (int i = 0; i < SUBJECTS; i++) {
            double grade;
            do {
                System.out.print("Enter grade for " + SUBJECT_CODES[i] + ": ");
                grade = sc.nextDouble();
            } while (!validateGrade(grade));

            grades[index][i] = grade;
        }
    }

    static void computeGWA() {
        sc.nextLine();
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        int index = findStudentByID(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        double sum = 0;
        for (int i = 0; i < SUBJECTS; i++) {
            sum += grades[index][i];
        }

        double gwa = sum / SUBJECTS;
        System.out.printf("GWA: %.2f%n", gwa);
    }

    static void displayAllStudents() {
        for (int i = 0; i < studentCount; i++) {
            displayStudent(i);
        }
    }

    static void displayStudent(int i) {
        System.out.println(studentIDs[i] + ", " +
                studentNames[i] + ", " +
                course[i] + ", " +
                yearLevel[i]);
    }

    static int findStudentByID(String id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIDs[i].equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    static boolean validateStudentID(String id) {
        return id.matches("STU-\\d{3}");
    }

    static boolean validateName(String name) {
        return name.matches("[A-Za-z ]+");
    }

    static boolean validateGrade(double grade) {
        return grade >= 1.0 && grade <= 5.0;
    }

    static String normalizeName(String name) {
        name = name.trim().replaceAll("\\s+", " ");
        String[] parts = name.toLowerCase().split(" ");
        StringBuilder result = new StringBuilder();

        for (String p : parts) {
            result.append(Character.toUpperCase(p.charAt(0)))
                  .append(p.substring(1))
                  .append(" ");
        }
        return result.toString().trim();
    }
}