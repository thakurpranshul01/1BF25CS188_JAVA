import java.util.*;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> stops = new LinkedList<>();

        int choice, pos;
        String stop;

        do {
            System.out.println("\n--- BUS ROUTE MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter stop name: ");
                    stop = sc.nextLine();

                    stops.addFirst(stop);
                    System.out.println("Stop added at beginning.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    stop = sc.nextLine();

                    stops.addLast(stop);
                    System.out.println("Stop added at end.");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    stop = sc.nextLine();

                    System.out.print("Enter position (0-based): ");
                    pos = Integer.parseInt(sc.nextLine());

                    if (pos >= 0 && pos <= stops.size()) {
                        stops.add(pos, stop);
                        System.out.println("Stop added successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    stop = sc.nextLine();

                    if (stops.remove(stop)) {
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    pos = Integer.parseInt(sc.nextLine());

                    if (pos >= 0 && pos < stops.size()) {
                        stops.remove(pos);
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    stop = sc.nextLine();

                    if (stops.contains(stop)) {
                        System.out.println("Stop found at position: "
                                           + stops.indexOf(stop));
                    } else {
                        System.out.println("Stop not found.");
                    }
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);

        sc.close();
    }
}
