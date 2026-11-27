import java.util.Scanner;
class Student{
    String usn;
    String Name;

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter usn: ");
        usn = sc.nextLine();
        System.out.print("Enter name: ");
        Name = sc.nextLine();
    }

    void display(){
        System.out.println("usn: "+usn);
        System.out.println("Name: "+Name);
    }
}

class Main{
    public static void main(String[] args){
        System.out.print("Enter no of students: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student s[] = new Student[n];

        for(int i = 0;i < n;i++){
            s[i] = new Student();
            System.out.println("Enter the details of student "+(i+1));
            s[i].accept();
        }
        System.out.println("Student details\n");
        for(int i = 0;i < n;i++){
            System.out.println("Details of student "+(i+1));
            s[i].display();
        }
    }
}