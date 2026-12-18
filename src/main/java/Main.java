import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ScholarshipManager manager = new ScholarshipManager();

    public static void main(String[] args) {
        manager.loadAll();
        while (true) {
            System.out.println("\n\n========== SCHOLARMATCH ==========");
            System.out.println();
            System.out.println("1. Existing Student Login");
            System.out.println();
            System.out.println("2. New Student Registration");
            System.out.println();
            System.out.println("3. Admin Login");
            System.out.println();
            System.out.println("4. Exit");
            System.out.println();
            int choice = InputUtil.readInt(sc, "Enter choice: ", 1, 4);
            switch (choice) {
                case 1: studentLogin(); break;
                case 2: registerStudent(); break;
                case 3: admin(); break;
                case 4:
                    manager.saveAll();
                    System.out.println("\nThank you for using ScholarMatch. Goodbye!");
                    return;
            }
        }
    }

    static void studentLogin() {
        System.out.println("\n========== STUDENT LOGIN ==========");
        System.out.println();
        String id = InputUtil.nonEmpty(sc, "Student ID: ");
        System.out.println();
        String password = InputUtil.nonEmpty(sc, "Password: ");
        System.out.println();
        Student student = manager.authenticate(id, password);
        if (student == null) {
            System.out.println("\nInvalid Student ID or password. Please try again.\n");
            return;
        }
        System.out.println("\nLogin successful. Welcome, " + student.name + "!\n");
        studentMenu(student);
    }

    static void registerStudent() {
        System.out.println("\n========== NEW STUDENT REGISTRATION ==========");
        System.out.println();
        String name = InputUtil.nonEmpty(sc, "Full name: ");
        System.out.println();
        String email = InputUtil.nonEmpty(sc, "Email: ");
        System.out.println();
        int age = InputUtil.readInt(sc, "Age: ", 15, 100);
        System.out.println();
        String course = InputUtil.nonEmpty(sc, "Course: ");
        System.out.println();
        int year = InputUtil.readInt(sc, "Study year: ", 1, 10);
        System.out.println();
        double marks = InputUtil.readDouble(sc, "Academic marks (%): ", 0, 100);
        System.out.println();
        double income = InputUtil.readDouble(sc, "Annual family income: ", 0, 100000000);
        System.out.println();
        String category = InputUtil.nonEmpty(sc, "Category: ");
        System.out.println();
        String password = InputUtil.nonEmpty(sc, "Create password: ");

        Student student = manager.register(name, email, age, course, year, marks, income, category, password);
        System.out.println();
        System.out.println("\nRegistration successful!");
        System.out.println();
        System.out.println("Your Student ID: " + student.id);
        System.out.println();
        System.out.println("Please use this ID and your password to log in next time.\n");
        System.out.println();
        studentMenu(student);
    }

static void studentMenu(Student student) {
    while (true) {
        System.out.println("\n========== STUDENT DASHBOARD ==========");
        System.out.println();
        System.out.println("Logged in as: " + student.name + " (" + student.id + ")");
        System.out.println();
        System.out.println("1. View My Profile");
        System.out.println();
        System.out.println("2. Check Scholarship Eligibility");
        System.out.println();
        System.out.println("3. View Available Scholarships");
        System.out.println();
        System.out.println("4. Apply for Scholarship");
        System.out.println();
        System.out.println("5. Track My Applications");
        System.out.println();
        System.out.println("6. Logout");
        System.out.println();
        int choice = InputUtil.readInt(sc, "Enter choice: ", 1, 6);

        switch (choice) {
            case 1:
                showProfile(student);
                break;
            case 2:
                eligibility(student);
                break;
            case 3:
                manager.showScholarships();
                break;
            case 4:
                applyScholarship(student);
                break;
            case 5:
                manager.track(student.id);
                break;
            case 6:
                System.out.println("\nLogged out successfully.\n");
                return;
        }
    }
}

    static void showProfile(Student s) {
        System.out.println("\n========== MY PROFILE ==========");
        System.out.println();
        System.out.println("Student ID       : " + s.id);
        System.out.println();
        System.out.println("Name             : " + s.name);
        System.out.println();
        System.out.println("Email            : " + s.email);
        System.out.println();
        System.out.println("Age              : " + s.age);
        System.out.println();
        System.out.println("Course           : " + s.course);
        System.out.println();
        System.out.println("Study Year       : " + s.year);
        System.out.println();
        System.out.println("Academic Marks   : " + s.marks + "%");
        System.out.println();
        System.out.println("Annual Income    : " + InputUtil.money(s.income));
        System.out.println();
        System.out.println("Category          : " + s.category);
        System.out.println();
    }

    static void eligibility(Student s) {
        System.out.println("\n========== SCHOLARSHIP ELIGIBILITY ==========");
        System.out.println();
        for (Scholarship sh : manager.scholarships) {
            System.out.println("\nScholarship: " + sh.name + " (" + sh.id + ")");
            List<String> gaps = MatchingEngine.gaps(s, sh);
            if (gaps.isEmpty()) {
                System.out.println("Status: ELIGIBLE");
                System.out.println();
                System.out.println("Matching score: " + MatchingEngine.score(s, sh) + "/100");
            } else {
                System.out.println("Status: NOT ELIGIBLE");
                System.out.println();
                for (String gap : gaps) System.out.println(" - " + gap);
            }
        }
        System.out.println();
    }
    
    static void applyScholarship(Student student) {
    System.out.println("\n========== APPLY FOR SCHOLARSHIP ==========");
    System.out.println();

    manager.showScholarships();

    String scholarshipId = InputUtil.nonEmpty(
            sc, "\nEnter Scholarship ID to apply: ");

    Scholarship scholarship = manager.scholarship(scholarshipId);

    if (scholarship == null) {
        System.out.println("Invalid Scholarship ID.");
        return;
    }

    // Check eligibility
    List<String> gaps = MatchingEngine.gaps(student, scholarship);

    if (!gaps.isEmpty()) {
        System.out.println("\nApplication cannot be submitted.");
        System.out.println();
        System.out.println("You are not eligible because:");

        for (String gap : gaps) {
            System.out.println(" - " + gap);
        }
        return;
    }

    // Save the application and prevent duplicate applications
    boolean submitted = manager.apply(student.id, scholarship.id);

    if (!submitted) {
        System.out.println(
                "\nYou have already applied for this scholarship.");
                System.out.println();
        return;
    }

    System.out.println("\nApplication submitted successfully!");
    System.out.println();
    System.out.println("Scholarship : " + scholarship.name);

    for (Application app : manager.getApplications()) {
        if (app.studentId.equalsIgnoreCase(student.id)
                && app.scholarshipId.equalsIgnoreCase(scholarship.id)) {
            System.out.println("Application ID : " + app.id);
            System.out.println();
            System.out.println("Status         : " + app.status);
            break;
        }
    }

    System.out.println(
            "\nChoose 'Track My Applications' to check your status.");
}

    static void admin() {
        System.out.println("\n========== ADMIN LOGIN ==========");
        System.out.println();
        String username = InputUtil.nonEmpty(sc, "Username: ");
        System.out.println();
        String password = InputUtil.nonEmpty(sc, "Password: ");
        System.out.println();
        if (!username.equals("admin") || !password.equals("admin123")) {
            System.out.println("\nInvalid admin login.\n");
            return;
        }
        System.out.println("\nAdmin login successful.\n");
        while (true) {
            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println();
            System.out.println("1. View Student Dataset");
            System.out.println();
            System.out.println("2. Add Scholarship");
            System.out.println();
            System.out.println("3. Update Application Status");
            System.out.println();
            System.out.println("4. Application Status Analysis (Pie Chart)");
            System.out.println();
            System.out.println("5. Logout");
            System.out.println();
            int choice = InputUtil.readInt(sc, "Enter choice: ", 1, 5);
            if (choice == 5) {
                System.out.println("\nAdmin logged out.\n");
                return;
            }
            if (choice == 1) manager.showStudents();
            else if (choice == 2) addScholarship();
            else if (choice == 3) updateApplication();
            else if (choice == 4) ApplicationStatusChart.show(manager.getApplications());
        }
    }

    static void addScholarship() {
        System.out.println("\n========== ADD SCHOLARSHIP ==========");
        System.out.println();
        String name = InputUtil.nonEmpty(sc, "Name: ");
        String description = InputUtil.nonEmpty(sc, "Description: ");
        double marks = InputUtil.readDouble(sc, "Minimum marks: ", 0, 100);
        double income = InputUtil.readDouble(sc, "Maximum income: ", 0, 100000000);
        String category = InputUtil.nonEmpty(sc, "Category (ALL or category): ");
        String course = InputUtil.nonEmpty(sc, "Course (ALL or course): ");
        int year = InputUtil.readInt(sc, "Minimum year: ", 1, 10);
        double award = InputUtil.readDouble(sc, "Award amount: ", 0, 100000000);
        String deadline = InputUtil.nonEmpty(sc, "Deadline: ");
        Scholarship added = manager.addScholarship(name, description, marks, income, category, course, year, award, deadline);
        System.out.println("\nScholarship added successfully. ID: " + added.id + "\n");
    }

    static void updateApplication() {
        System.out.println("\n========== UPDATE APPLICATION STATUS ==========");
        System.out.println();
        String id = InputUtil.nonEmpty(sc, "Application ID: ");
        System.out.println();
        String status = InputUtil.nonEmpty(sc, "Status (SUBMITTED/PENDING/APPROVED/REJECTED): ").toUpperCase();
        System.out.println();
        System.out.println(manager.updateStatus(id, status) ? "\nStatus updated successfully.\n" : "\nInvalid application ID or status.\n");
    }
}
