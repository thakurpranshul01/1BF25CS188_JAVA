class BusReservation {
    boolean seatBooked = false;

    // Synchronized booking method
synchronized void bookSeat(String customerName) {
    if (!seatBooked) {
        System.out.println(customerName +" found the seat available.");
        try {
            Thread.sleep(100);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
        seatBooked = true;
        System.out.println(customerName +" successfully booked the seat.");
    }
    else{
        System.out.println(customerName +" failed to book. Seat already booked.");
    }
}
}

class Customer extends Thread {
    BusReservation bus;

    Customer(BusReservation bus, String name) {
        super(name);
        this.bus = bus;
    }

    public void run() {
        bus.bookSeat(Thread.currentThread().getName());
    }
}

class Main {
    public static void main(String args[]) {
        BusReservation bus = new BusReservation();
        Customer c1 = new Customer(bus,
                "Customer 1");
        Customer c2 = new Customer(bus,
                "Customer 2");
        c1.start();
        c2.start();
    }
}