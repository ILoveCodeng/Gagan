import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

class BusReservation {
    private boolean seatBooked = false;

    // The barrier lets both customers check the seat before either books it.
    void bookWithoutSynchronization(String customer, CyclicBarrier barrier) {
        try {
            if (!seatBooked) {
                barrier.await();
                seatBooked = true;
                System.out.println(customer + " booked the seat.");
            } else {
                System.out.println(customer + " could not book the seat.");
            }
        } catch (Exception e) {
            System.out.println(customer + "'s booking was interrupted.");
        }
    }

    synchronized void bookWithSynchronization(String customer) {
        if (!seatBooked) {
            seatBooked = true;
            System.out.println(customer + " booked the seat.");
        } else {
            System.out.println(customer + " could not book the seat.");
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Without synchronization:");
        BusReservation unsafeReservation = new BusReservation();
        CyclicBarrier barrier = new CyclicBarrier(2);

        Thread customer1 = new Thread(() ->
                unsafeReservation.bookWithoutSynchronization("Customer 1", barrier));
        Thread customer2 = new Thread(() ->
                unsafeReservation.bookWithoutSynchronization("Customer 2", barrier));

        customer1.start();
        customer2.start();
        customer1.join();
        customer2.join();

        System.out.println("\nWith synchronization:");
        BusReservation safeReservation = new BusReservation();
        CountDownLatch start = new CountDownLatch(1);

        Thread customer3 = new Thread(() -> {
            try {
                start.await();
                safeReservation.bookWithSynchronization("Customer 1");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread customer4 = new Thread(() -> {
            try {
                start.await();
                safeReservation.bookWithSynchronization("Customer 2");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        customer3.start();
        customer4.start();
        start.countDown();
        customer3.join();
        customer4.join();
    }
}
