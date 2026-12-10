import java.awt.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TicketBookingSimulation {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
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

            switch (choice) {
                case 1:
                    int movieChoice = chooseMovie();
                    int scheduleChoice = scheduleMovie(movieChoice);
                    checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, true);

                    System.out.print("Enter reservation name: ");
                    String reservationName = kbd.nextLine();
                    int numberOfSeats = readChoice("Enter number of seats to reserve: ", 1, 10);
                    int availableSeats = checkAvailableSeats(cinemaSeatName, movieChoice, scheduleChoice, false);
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
                    enterSeats(cinemaSeats, cinemaSeatName, movieChoice, scheduleChoice,
                            reservationName, numberOfSeats, bookedSeats);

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
        System.out.println("Available Movies:");
        System.out.println("[1] Action Blast");
        System.out.println("[2] Comedy Hour");
        System.out.println("[3] Drama Nights");
        System.out.println("[4] Sci-Fi Saga");
        int movieChoice = readChoice("Select a movie: ", 1, 4);
        return movieChoice - 1;
    } // end of chooseMovie method

    public static int scheduleMovie(int movieChoice) {
        String[] movieNames = {"Action Blast", "Comedy Hour", "Drama Nights", "Sci-Fi Saga"};
        System.out.println("Available Showtimes for " +  movieNames[movieChoice]  + ":");
        System.out.println("[1] 1:00 PM – Regular (₱450)");
        System.out.println("[2] 3:00 PM – Regular (₱450)");
        System.out.println("[3] 5:00 PM – 3D (₱950)");
        System.out.println("[4] 7:00 PM – Director’s Cut (₱1500)");
        int scheduleChoice = readChoice("Select showtime: ", 1, 4);
        return scheduleChoice - 1;
    } // end of scheduleMovie method

    public static int checkAvailableSeats(String[][][] cinemaSeatName, int movieChoice, int scheduleChoice, boolean display) {
        String[] seats = cinemaSeatName[movieChoice][scheduleChoice];
        int vacant = 0;
        System.out.println("Available Seats:");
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

    public static void enterSeats(int[][][] cinemaSeats, String[][][] cinemaSeatName, int movieChoice,
                                  int scheduleChoice, String reservationName, int numberOfSeats, int[] bookedSeats) {
        Scanner kbd = new Scanner(System.in);
        for (int seatsReserved = 0; seatsReserved < numberOfSeats; seatsReserved++) {
            if (numberOfSeats == 10) { // skips the for loop if reserving 10 seats
                for (int seatNumber = 0; seatNumber < cinemaSeats.length ; seatNumber++) {
                    cinemaSeats[movieChoice][scheduleChoice][seatNumber] = seatNumber;
                    cinemaSeatName[movieChoice][scheduleChoice][seatNumber] = reservationName;
                    bookedSeats[seatsReserved] = seatNumber;
                }
                break;
            }
            int seatNumber = readChoice("Enter seat number: ", 1, 10);
            while (cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] != 0) {
                System.out.println("[Notice]: Seat " + seatNumber + " is currently occupied.");
                System.out.print("Enter another seat number: ");
                seatNumber = readChoice("Enter seat number: ", 1, 10);
            }

            cinemaSeats[movieChoice][scheduleChoice][seatNumber - 1] = seatNumber;
            cinemaSeatName[movieChoice][scheduleChoice][seatNumber - 1] = reservationName;
            bookedSeats[seatsReserved] = seatNumber;
        }
    }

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

    public static void cancelSeats (int movieChoice, int scheduleChoice, int[][][]cinemaSeats, String[][][]cinemaSeatName, int[] bookedSeats) {
        for (int i = 0; i < bookedSeats.length; i++) {
            int seatIdx = bookedSeats[i] - 1;
            cinemaSeats[movieChoice][scheduleChoice][seatIdx] = 0;
            cinemaSeatName[movieChoice][scheduleChoice][seatIdx] = "VACANT";
        } System.out.println("[Notice]: Payment cancelled. Reserved seats are now vacant again.");
    } // end of cancelSeats method

    public static int readChoice(String instruction, int min, int max) {
        Scanner kbd = new Scanner(System.in);
        while (true) {
            System.out.print(instruction);
            String choice = kbd.nextLine().trim();
            try {
                int number = Integer.parseInt(choice);
                if (number >= min && number <= max) { return number; }
                else { System.out.println("[Warning]: Enter only one value between " + min + " and " + max + "."); }
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("[Warning]: Enter only one value from the given selection.");
            }
        }
    }

} // end of TicketBookingSimulation class
