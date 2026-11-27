import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {

    boolean seats[] = new boolean[10];
    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 10) {
            throw new IllegalArgumentException("Invalid seat number!");
        }
        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Error :Seat already booked!");
        }
        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " reserved successfully!");
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter seat number (1-10): ");
            int seatNo = Integer.parseInt(sc.nextLine());
            r.reserveSeat(seatNo);

            System.out.print("Enter another seat(1-10): ");
            int seat2 = Integer.parseInt(sc.nextLine());
            r.reserveSeat(seat2);
        }
        catch (NumberFormatException e){
            System.out.println("Invalid input! Please enter a valid number.");
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
        finally {
            System.out.println("Transaction completed.");
        }

        sc.close();
    }
}
