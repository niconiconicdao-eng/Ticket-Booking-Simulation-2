
import java.awt.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TicketBookingSimulation {

    static Scanner kbd = new Scanner(System.in);

    public static void main(String[] args) {

        int[][][] cinemaSeats = new int[4][4][10];

        for (int movie = 0; movie < cinemaSeats.length; movie++) {
            for (int schedule = 0; schedule < cinemaSeats[movie].length; schedule++) {
                for (int seats = 0; seats < cinemaSeats[movie][schedule].length; seats++) {
                    cinemaSeats[movie][schedule][seats] = 0;
                }
            }
        }

        String[][][] cinemaSeatName = new String[4][4][10];

        for (int movie = 0; movie < cinemaSeatName.length; movie++) {
            for (int schedule = 0; schedule < cinemaSeatName[movie].length; schedule++) {
                for (int seats = 0; seats < cinemaSeatName[movie][schedule].length; seats++) {
                    cinemaSeatName[movie][schedule][seats] = "VACANT";
                }
            }
        }

        while (true) {

            System.out.println(" --- Ticket Booking System ---");
            System.out.println("[1] Reserve Movie Ticket");
            System.out.println("[2] Cancel Movie Ticket");
            System.out.println("[3] Check Available Seats");
            System.out.println("[4] Exit");

            int choice = readChoice("Select an option: ", 1, 4);

            int movieChoice;
            int scheduleChoice;

            switch (choice) {

                case 1:
                    movieChoice = chooseMovie();
                    scheduleChoice = scheduleMovie(movieChoice);

                    checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, true);

                    System.out.print("Enter reservation name: ");
                    String reservationName = kbd.nextLine();

                    int numberOfSeats = readChoice("Enter number of seats to reserve: ", 1, 10);

                    int availableSeats = checkAvailableSeats(
                            cinemaSeatName, movieChoice, scheduleChoice, false
                    );

                    if (availableSeats == 0) {
                        System.out.println("[Notice]: This showtime is fully booked.");
                        break;
                    }

                    while (numberOfSeats < 1 || numberOfSeats > availableSeats) {
                        System.out.println("[Notice]: Only " + availableSeats + " seat(s) left.");
                        numberOfSeats = readChoice("Enter number of seats to reserve: ", 1, availableSeats);
                    }

                    int[] bookedSeats = new int[numberOfSeats];

                    enterSeats(cinemaSeats, cinemaSeatName, movieChoice, scheduleChoice,
                            reservationName, numberOfSeats, bookedSeats);

                    boolean isPaid = getPrice(movieChoice, scheduleChoice, reservationName,
                            numberOfSeats, bookedSeats);

                    if (!isPaid) {
                        cancelSeats(movieChoice, scheduleChoice, cinemaSeats,
                                cinemaSeatName, bookedSeats);
                    }

                    break;

                case 2:
                    cancelMovieTicket(cinemaSeats, cinemaSeatName);
                    break;

                case 3:
                    movieChoice = chooseMovie();
                    scheduleChoice = scheduleMovie(movieChoice);

                    checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, true);
                    break;

                case 4:
                    System.out.println("Thank you for using the Ticket Booking System!");
                    System.exit(0);
                    break;
            }
        }
    }

    public static int chooseMovie() {

        System.out.println("Available Movies:");
        System.out.println("[1] Action Blast");
        System.out.println("[2] Comedy Hour");
        System.out.println("[3] Drama Nights");
        System.out.println("[4] Sci-Fi Saga");

        int movieChoice = readChoice("Select a movie: ", 1, 4);

        return movieChoice - 1;
    }

    public static int scheduleMovie(int movieChoice) {

        String[] movieNames = {"Action Blast", "Comedy Hour", "Drama Nights", "Sci-Fi Saga"};

        System.out.println("Available Showtimes for " + movieNames[movieChoice] + ":");
        System.out.println("[1] 1:00 PM – Regular (₱450)");
        System.out.println("[2] 3:00 PM – Regular (₱450)");
        System.out.println("[3] 5:00 PM – 3D (₱950)");
        System.out.println("[4] 7:00 PM – Director’s Cut (₱1500)");

        int scheduleChoice = readChoice("Select showtime: ", 1, 4);

        return scheduleChoice - 1;
    }

    public static int checkAvailableSeats(String[][][] cinemaSeatName,
                                          int movieChoice, int scheduleChoice, boolean display) {

        String[] seats = cinemaSeatName[movieChoice][scheduleChoice];
        int vacant = 0;

        System.out.println("Available Seats:");

        for (int i = 0; i < seats.length; i++) {

            if (display) {
                if (i == 0) {
                    System.out.print("\tFRONT ROW: | \t");
                }

                System.out.print("[" + (i + 1) + "] " + seats[i] + "\t|\t");

                if (i == 4) {
                    System.out.print("\n\tBACK ROW:  | \t");
                }
            }

            if (seats[i].equals("VACANT")) {
                vacant++;
            }
        }

        if (display) {
            System.out.println("\nTotal Vacant Seats: " + vacant + "\n");
        }

        return vacant;
    }

    public static void enterSeats(int[][][] cinemaSeats, String[][][] cinemaSeatName,
                                  int movieChoice, int scheduleChoice,
                                  String reservationName, int numberOfSeats, int[] bookedSeats) {

        for (int seatsReserved = 0; seatsReserved < numberOfSeats; seatsReserved++) {

            if (numberOfSeats == 10) {

                for (int seatNumber = 0; seatNumber < 10; seatNumber++) {

                    cinemaSeats[movieChoice][scheduleChoice][seatNumber] = seatNumber + 1;
                    cinemaSeatName[movieChoice][scheduleChoice][seatNumber] = reservationName;
                    bookedSeats[seatNumber] = seatNumber + 1;
                }

                break;
            }

            int seatNumber = readChoice("Enter seat number: ", 1, 10);

            while (cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] != 0) {

                System.out.println("[Notice]: Seat " + seatNumber + " is currently occupied.");

                seatNumber = readChoice("Enter another seat number: ", 1, 10);
            }

            cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] = seatNumber;
            cinemaSeatName[movieChoice][scheduleChoice][seatNumber - 1] = reservationName;
            bookedSeats[seatsReserved] = seatNumber;
        }
    }

    public static boolean getPrice(int movieChoice, int scheduleChoice,
                                   String reservationName, int seatsReserved, int[] bookedSeats) {

        int[] schedulePrice = {450, 450, 950, 1500};

        int totalCost = schedulePrice[scheduleChoice] * seatsReserved;

        String[] movieName = {"Action Blast", "Comedy Hour", "Drama Nights", "Sci-Fi Saga"};
        String[] schedule = {"1:00 PM", "3:00 PM", "5:00 PM", "7:00 PM"};

        System.out.println("Total cost: ₱" + totalCost);
        System.out.print("Enter payment amount: ");

        int cashTendered = readChoice(" ", 0, Integer.MAX_VALUE);

        while (cashTendered < totalCost) {

            System.out.println("[Notice]: The amount of cash tendered is not enough");
            System.out.println("[1] Enter new amount");
            System.out.println("[2] Cancel payment");

            int choice = readChoice("Select an option: ", 1, 2);

            if (choice == 1) {
                cashTendered = readChoice("Enter new payment amount: ", 0, Integer.MAX_VALUE);
            } else {
                return false;
            }
        }

        System.out.println("Payment Successful! ");
        System.out.println("Change: ₱" + (cashTendered - totalCost));
        System.out.println("Booking confirmed for " + reservationName);
        System.out.println("Movie: " + movieName[movieChoice]);
        System.out.println("Schedule: " + schedule[scheduleChoice]);

        System.out.print("Reserved Seats: ");

        for (int i = 0; i < bookedSeats.length; i++) {

            System.out.print("[" + bookedSeats[i] + "]");

            if (i < bookedSeats.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();

        return true;
    }

    // Cancel a selected number of tickets
    public static void cancelMovieTicket(int[][][] cinemaSeats, String[][][] cinemaSeatName) {

        int movieChoice = chooseMovie();
        int scheduleChoice = scheduleMovie(movieChoice);

        System.out.print("Enter reservation name to cancel: ");
        String cancelName = kbd.nextLine();

        int matchingSeats = 0;
        int[] schedulePrice = {450, 450, 950, 1500};

        // Count seats registered under the reservation name
        for (int i = 0; i < 10; i++) {

            if (cinemaSeats[movieChoice][scheduleChoice][i] != 0 &&
                    cinemaSeatName[movieChoice][scheduleChoice][i].equalsIgnoreCase(cancelName)) {

                matchingSeats++;
            }
        }

        if (matchingSeats == 0) {
            System.out.println("No reservation found under that name.");
            return;
        }

        System.out.println("Total seats reserved under " + cancelName + ": " + matchingSeats);

        int numberToCancel = readChoice(
                "How many tickets would you like to cancel? ",
                1,
                matchingSeats
        );

        int cancelledSeats = 0;

        // Cancel only the requested number of seats
        for (int i = 0; i < 10 && cancelledSeats < numberToCancel; i++) {

            if (cinemaSeats[movieChoice][scheduleChoice][i] != 0 &&
                    cinemaSeatName[movieChoice][scheduleChoice][i].equalsIgnoreCase(cancelName)) {

                cinemaSeats[movieChoice][scheduleChoice][i] = 0;
                cinemaSeatName[movieChoice][scheduleChoice][i] = "VACANT";

                cancelledSeats++;
            }
        }

        int totalCost = cancelledSeats * schedulePrice[scheduleChoice];
        double refund = totalCost * 0.70;

        System.out.println("Reservation cancelled for " + cancelName + ".");
        System.out.println("Number of seats cancelled: " + cancelledSeats);
        System.out.println("Refund Amount: ₱" + refund);
    }

    public static boolean cashReturn(int cashTendered, int totalCost) {

        while (cashTendered < totalCost) {

            System.out.println("[Notice]: The amount of cash tendered is not enough");
            System.out.println("[1] Enter new amount");
            System.out.println("[2] Cancel payment");

            int choice = readChoice("Select an option: ", 1, 2);

            if (choice == 1) {
                cashTendered = readChoice("Enter new payment amount: ", 0, Integer.MAX_VALUE);
            } else {
                return false;
            }
        }

        return true;
    }

    public static void cancelSeats(int movieChoice, int scheduleChoice,
                                   int[][][] cinemaSeats, String[][][] cinemaSeatName,
                                   int[] bookedSeats) {

        for (int i = 0; i < bookedSeats.length; i++) {

            int seatIdx = bookedSeats[i] - 1;

            cinemaSeats[movieChoice][scheduleChoice][seatIdx] = 0;
            cinemaSeatName[movieChoice][scheduleChoice][seatIdx] = "VACANT";
        }

        System.out.println("[Notice]: Payment cancelled. Reserved seats are now vacant again.");
    }

    public static int readChoice(String instruction, int min, int max) {

        while (true) {

            System.out.print(instruction);

            String choice = kbd.nextLine().trim();

            try {

                int number = Integer.parseInt(choice);

                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println("[Warning]: Enter only one value between " + min + " and " + max + ".");
                }

            } catch (NumberFormatException | InputMismatchException e) {

                System.out.println("[Warning]: Enter only one value from the given selection.");
            }
        }
    }

}
