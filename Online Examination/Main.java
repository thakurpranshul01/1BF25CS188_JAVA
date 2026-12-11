import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, Name;
    Integer Marks;
    Result status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        // Autoboxing
        Marks = m;

        // Unboxing
        int marks = Marks;

        if (marks == -1) {
            status = Result.ABSENT;
        }
        else if (marks >= 40) {
            status = Result.PASS;
        }
        else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\n----- Examination Result -----");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result: " + status);
    }
}

class Main {
    public static void main(String args[]) {
        Student s = new Student();

        s.accept();
        s.display();
    }
}
