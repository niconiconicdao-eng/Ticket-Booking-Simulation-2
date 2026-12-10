import java.awt.*;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TicketBookingSimulation {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        int[][][] cinemaSeats = new int[][][]{ // MOVIES ——— (int[x][][])
                { // 1: Action Blast ——— (int[][x][])
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 1. 1:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 2. 3:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 3. 5:00 PM – 3D (₱950)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
                { // 2: Comedy Hour
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 1. 1:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 2. 3:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 3. 5:00 PM – 3D (₱950)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
                { // 3: Drama Nights
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 1. 1:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 2. 3:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 3. 5:00 PM – 3D (₱950)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
                { // 4: Sci-Fi Saga
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 1. 1:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 2. 3:00 PM – Regular (₱450)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 3. 5:00 PM – 3D (₱950)
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
        };

        String[][][] cinemaSeatName = new String[][][]{ // MOVIES ——— (String[x][][])
                { // 1: Action Blast ——— (String[][x][])
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 1. 1:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 2. 3:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 3. 5:00 PM – 3D (₱950)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
                { // 2: Comedy Hour
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 1. 1:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 2. 3:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 3. 5:00 PM – 3D (₱950)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
                { // 3: Drama Nights
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 1. 1:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 2. 3:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 3. 5:00 PM – 3D (₱950)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
                { // 4: Sci-Fi Saga
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 1. 1:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 2. 3:00 PM – Regular (₱450)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 3. 5:00 PM – 3D (₱950)
                        {"VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT", "VACANT"}, // 4. 7:00 PM – Director’s Cut (₱1500)
                },
        };

        while (true) {
            System.out.println(" --- Ticket Booking System ---");
            System.out.println("[1] Reserve Movie Ticket");
            System.out.println("[2] Cancel Movie Ticket");
            System.out.println("[3] Check Available Seats");
            System.out.println("[4] Exit");
            System.out.print("Select an option: ");
            int choice = readChoice("Select an option: ", 1, 4);

            switch (choice) {
                case 1:
                    int movieChoice = chooseMovie();
                    int scheduleChoice = scheduleMovie(movieChoice);
                    System.out.println("Available Seats:");
                    checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, true);

                    System.out.print("Enter reservation name: ");
                    String reservationName = kbd.nextLine();

                    System.out.print("Enter number of seats to reserve: ");
                    int numberOfSeats = readChoice("Select an option: ", 1, 10);

                    int availableSeats = checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, false); // Calculates available Seats by invoking checkAvailableSeats method with given parameters
                    if (availableSeats == 0) {
                        System.out.println("[Notice]: This showtime is fully booked.");
                        break;
                    }

                    while (numberOfSeats < 1 || numberOfSeats > availableSeats) {
                        System.out.println("[Notice]: Only " + availableSeats + " seat(s) left.");
                        System.out.print("Enter number of seats to reserve: ");
                        numberOfSeats = Integer.parseInt(kbd.nextLine());
                    }

                    int[] bookedSeats = new int[numberOfSeats];

                    for (int seatsReserved = 0; seatsReserved < numberOfSeats; seatsReserved++) {
                        if (numberOfSeats == 10) {
                            for (int seatNumber = 0; seatNumber <= 10 ; seatNumber++) {
                                cinemaSeats[movieChoice][scheduleChoice][seatNumber] = seatNumber;
                                cinemaSeatName[movieChoice][scheduleChoice][seatNumber] = reservationName;
                                bookedSeats[seatsReserved] = seatNumber;
                            }
                            break;
                        }
                        System.out.print("Enter seat number: ");
                        int seatNumber = Integer.parseInt(kbd.nextLine());
                        // [Input Validation]
                        while (seatNumber < 1 || seatNumber > 10 || cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] != 0) {
                            System.out.print("[Warning]: Please enter a valid seat number: ");
                            seatNumber = Integer.parseInt(kbd.nextLine());
                        }
                        // [Input Validation]
                        while (cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] != 0) {
                            System.out.println("[Notice]: Seat " + seatNumber + " is currently occupied.");
                            System.out.print("Enter another seat number: ");
                            seatNumber = Integer.parseInt(kbd.nextLine());
                        }

                        cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] = seatNumber;
                        cinemaSeatName[movieChoice][scheduleChoice][seatNumber - 1] = reservationName;
                        bookedSeats[seatsReserved] = seatNumber;
                    }

                    boolean isPaid = getPrice(movieChoice, scheduleChoice, reservationName, numberOfSeats, bookedSeats);
                    if (!isPaid) {
                        // Rollback: make the reserved seats vacant again
                        for (int i = 0; i < bookedSeats.length; i++) {
                            int seatIdx = bookedSeats[i] - 1;
                            cinemaSeats[movieChoice][scheduleChoice][seatIdx] = 0;
                            cinemaSeatName[movieChoice][scheduleChoice][seatIdx] = "VACANT";
                        } System.out.println("[Notice]: Payment cancelled. Reserved seats are now vacant again."); }
                    break;
                case 2: // Cancel Movie Ticket
                    movieChoice = chooseMovie();
                    scheduleChoice = scheduleMovie(movieChoice);

                    System.out.print("Enter reservation name to cancel: ");
                    String cancelName = kbd.nextLine();

                    int cancelledSeats = 0;
                    int[] schedulePrice = {450, 450, 950, 1500};

                    for (int i = 0; i < 10; i++) {
                        if (cinemaSeats[movieChoice][scheduleChoice][i] != 0
                                &&
                                cinemaSeatName[movieChoice][scheduleChoice][i].equalsIgnoreCase(cancelName))
                        {
                            cinemaSeats[movieChoice][scheduleChoice][i] = 0;
                            cinemaSeatName[movieChoice][scheduleChoice][i] = "VACANT";
                            cancelledSeats++;
                        }
                    }

                    if (cancelledSeats > 0) {
                        int totalCost = cancelledSeats * schedulePrice[scheduleChoice];
                        double refund = totalCost * 0.70;

                        System.out.println("Reservation cancelled for " + cancelName + ".");
                        System.out.println("Number of seats cancelled: " + cancelledSeats);
                        System.out.println("Refund Amount: ₱" + refund);
                    } else { System.out.println("No reservation found under that name."); }
                    break;
                case 3: // Check Available Seats
                    movieChoice = chooseMovie();
                    scheduleChoice = scheduleMovie(movieChoice);
                    checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, true);
                    break;
                case 4: // Exit
                    System.out.println("Thank you for using the Ticket Booking System! ");
                    System.exit(0);
                    break;
            } // end of switch statement
        } // end of while loop

    } // end of main method



    public static int chooseMovie() {
        Scanner rsrv = new Scanner(System.in);
        System.out.println("Available Movies:");
        System.out.println("[1] Action Blast");
        System.out.println("[2] Comedy Hour");
        System.out.println("[3] Drama Nights");
        System.out.println("[4] Sci-Fi Saga");
        System.out.print("Select a movie: ");
        int movieChoice = Integer.parseInt(rsrv.nextLine());
        while (movieChoice < 1 || movieChoice > 4) { // Input Validation
            System.out.println("[Warning]: Please choose from the given choices.");
            System.out.print("Select a movie: ");
            movieChoice = Integer.parseInt(rsrv.nextLine());
        } // Input Validation
        return movieChoice - 1;
    } // end of chooseMovie method

    public static int checkAvailableSeats(String[][][] cinemaSeatName, int movieChoice, int scheduleChoice, boolean display) {
        String[] seats = cinemaSeatName[movieChoice][scheduleChoice];
        int vacant = 0;

        for (int i = 0; i < seats.length; i++) {
            if (display) {
                if (i == 0) { System.out.print("\tFRONT ROW: | \t"); }
                System.out.print("[" + (i + 1) + "] " + seats[i] + "\t|\t");
                if (i == 4) { System.out.print("\n\tBACK ROW:  | \t"); }
            }
            if (seats[i].equals("VACANT")) { vacant++; }
        }

        if (display) { System.out.println("\nTotal Vacant Seats: " + vacant + "\n"); }
        return vacant;
    } // end of checkAvailableSeats method

    public static int scheduleMovie(int movieChoice) {
        Scanner rsrv = new Scanner(System.in);
        String[] movieNames = {"Action Blast", "Comedy Hour", "Drama Nights", "Sci-Fi Saga"};
        System.out.println("Available Showtimes for " +  movieNames[movieChoice]  + ":");
        System.out.println("[1] 1:00 PM – Regular (₱450)");
        System.out.println("[2] 3:00 PM – Regular (₱450)");
        System.out.println("[3] 5:00 PM – 3D (₱950)");
        System.out.println("[4] 7:00 PM – Director’s Cut (₱1500)");
        System.out.print("Select showtime: ");
        int scheduleChoice = Integer.parseInt(rsrv.nextLine());

        while (scheduleChoice < 1 || scheduleChoice > 4) { // Input Validation
            System.out.println("[Warning]: Please choose from the given choices.");
            System.out.print("Select a showtime: ");
            scheduleChoice = Integer.parseInt(rsrv.nextLine());
        } // Input Validation

        return scheduleChoice - 1;
    } // end of scheduleMovie method

    public static boolean getPrice(int movieChoice, int scheduleChoice, String reservationName, int seatsReserved, int[] bookedSeats) {
        Scanner kbd = new Scanner(System.in);
        int[] schedulePrice = {450, 450, 950, 1500};
        int totalCost = schedulePrice[scheduleChoice] * seatsReserved;
        String[] movieName = {"Action Blast", "Comedy Hour", "Drama Nights", "Sci-Fi Saga"};
        String[] schedule = {"1:00 PM", "3:00 PM", "5:00 PM", "7:00 PM"};
        System.out.println("Total cost: ₱" + (schedulePrice[scheduleChoice] * seatsReserved));
        System.out.print("Enter payment amount: ");
        int cashTendered = Integer.parseInt(kbd.nextLine());

        while (cashTendered < totalCost) { // Code for when the cash is not enough
            System.out.println("[Notice]: The amount of cash tendered is not enough");
            System.out.println("[1] Enter new amount");
            System.out.println("[2] Cancel payment");
            System.out.print("Select an option: ");
            int choice = Integer.parseInt(kbd.nextLine());
            // [Input Validation]
            while (choice < 1 || choice > 2) {
                System.out.println("[Warning]: Please choose from the given choices.");
                System.out.println("[1] Enter new amount");
                System.out.println("[2] Cancel payment");
                System.out.print("Select an option: ");
                choice = Integer.parseInt(kbd.nextLine());
            }
            if (choice == 1) {
                System.out.print("Enter new payment amount: ");
                cashTendered = Integer.parseInt(kbd.nextLine()); // loop checks the new amount
            } else {
                return false; // Option 2: cancel payment
            }
        }

        System.out.println("Payment Successful! ");
        System.out.println("Change: ₱" + (cashTendered - (schedulePrice[scheduleChoice] * seatsReserved)));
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
    } // end of getPrice method

    public static boolean cashReturn (int cashTendered, int totalCost) {
        while (cashTendered < totalCost) { // Code for when the cash is not enough
            System.out.println("[Notice]: The amount of cash tendered is not enough");
            System.out.println("[1] Enter new amount");
            System.out.println("[2] Cancel payment");
            System.out.print("Select an option: ");
            int choice = readChoice("Select an option: ", 1, 2);
            // [Input Validation]
            while (choice < 1 || choice > 2) {
                System.out.println("[Warning]: Please choose from the given choices.");
                System.out.println("[1] Enter new amount");
                System.out.println("[2] Cancel payment");
                System.out.print("Select an option: ");
                choice = readChoice("Select an option: ", 1, 2);
            }
        }
        return false;
    }

    public static int readChoice(String instruction, int min, int max) {
        Scanner kbd = new Scanner(System.in);
        System.out.print(instruction);
        String choice = kbd.nextLine().trim();
        while (true) {
            try {
                int number = Integer.parseInt(choice);
                if (number >= min && number <= max) { return number; }
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("[Warning]: Enter only one value from the given selection.");
            }
        }
    }

} // end of TicketBookingSimulation class
