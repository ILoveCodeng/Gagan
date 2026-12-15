import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private final boolean[] bookedSeats;

    Reservation(int totalSeats) {
        bookedSeats = new boolean[totalSeats];
    }

    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > bookedSeats.length) {
            throw new IllegalArgumentException("Invalid seat number.");
        }

        if (bookedSeats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat is already booked.");
        }

        bookedSeats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " reserved successfully.");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Reservation reservation = new Reservation(10);
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter seat number (1-10): ");
            int seat = Integer.parseInt(input.nextLine());
            reservation.reserveSeat(seat);
        } catch (NumberFormatException e) {
            System.out.println("Incorrect input. Enter a whole number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Transaction completed.");
            input.close();
        }
    }
}
