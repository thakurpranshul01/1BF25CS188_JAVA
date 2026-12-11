import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println("----------------------");
    }
}

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int choice;

        do {
            System.out.println("\n--- COLLEGE PLACEMENT SYSTEM ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = Double.parseDouble(sc.nextLine());

                    Student s = new Student(usn, name, branch, cgpa);

                    students.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    Student found = map.get(usn);

                    if (found != null) {
                        System.out.println("Student Found:");
                        found.display();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();

                    Student removed = map.remove(usn);

                    if (removed != null) {
                        students.remove(removed);
                        System.out.println("Student removed successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        System.out.println("\nRegistered Students:");

                        Iterator<Student> it = students.iterator();

                        while (it.hasNext()) {
                            Student st = it.next();
                            st.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
