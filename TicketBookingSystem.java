package project_movie_tickets ; 
import java.util.Scanner;

public class TicketBookingSystem {
    // Arrays to store data
    private String[] movies;
    private double[] moviePrices;
    private boolean[][] seats;
    private String[] bookedTickets;
    private int ticketCount;
    
    private Scanner scanner;
    
    public TicketBookingSystem() {
        // Initialize movies and prices
        movies = new String[]{"Avengers: Endgame", "The Dark Knight", "Inception", "Interstellar", "The Matrix"};
        moviePrices = new double[]{12.50, 11.00, 10.50, 13.00, 9.50};
        
        // Initialize seats (5 rows, 10 columns)
        seats = new boolean[5][10];
        bookedTickets = new String[50]; // Maximum 50 tickets
        ticketCount = 0;
        scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("🎬 Welcome to Movie Ticket Booking System! 🎬");
        
        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    displayMovies();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    cancelTicket();
                    break;
                case 5:
                    System.out.println("Thank you for using our booking system! 👋");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. View Available Movies");
        System.out.println("2. Book a Ticket");
        System.out.println("3. View My Bookings");
        System.out.println("4. Cancel a Ticket");
        System.out.println("5. Exit");
        System.out.println("=================");
    }
    
    private void displayMovies() {
        System.out.println("\n=== AVAILABLE MOVIES ===");
        for (int i = 0; i < movies.length; i++) {
            System.out.printf("%d. %-20s $%.2f\n", (i + 1), movies[i], moviePrices[i]);
        }
    }
    
    private void bookTicket() {
        displayMovies();
        int movieChoice = getIntInput("\nSelect a movie (1-" + movies.length + "): ") - 1;
        
        if (movieChoice < 0 || movieChoice >= movies.length) {
            System.out.println("Invalid movie selection!");
            return;
        }
        
        displaySeatingChart();
        
        // Get seat selection
        int row = getIntInput("Enter row number (1-5): ") - 1;
        int col = getIntInput("Enter seat number (1-10): ") - 1;
        
        if (row < 0 || row >= 5 || col < 0 || col >= 10) {
            System.out.println("Invalid seat selection!");
            return;
        }
        
        if (seats[row][col]) {
            System.out.println("Sorry, this seat is already booked!");
            return;
        }
        
        // Get customer details
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        
        // Calculate total amount
        double price = moviePrices[movieChoice];
        double tax = price * 0.08; // 8% tax
        double total = price + tax;
        
        // Display payment information
        System.out.println("\n=== PAYMENT DETAILS ===");
        System.out.printf("Movie: %s\n", movies[movieChoice]);
        System.out.printf("Seat: Row %d, Seat %d\n", row + 1, col + 1);
        System.out.printf("Ticket Price: $%.2f\n", price);
        System.out.printf("Tax (8%%): $%.2f\n", tax);
        System.out.printf("Total Amount: $%.2f\n", total);
        
        // Process payment
        System.out.println("\n=== PAYMENT OPTIONS ===");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. Cash");
        
        int paymentChoice = getIntInput("Select payment method: ");
        processPayment(total, paymentChoice);
        
        // Book the seat
        seats[row][col] = true;
        
        // Save booking details
        String bookingDetails = String.format(
            "Name: %s, Email: %s, Movie: %s, Seat: R%dS%d, Total: $%.2f",
            name, email, movies[movieChoice], row + 1, col + 1, total
        );
        
        if (ticketCount < bookedTickets.length) {
            bookedTickets[ticketCount++] = bookingDetails;
        }
        
        System.out.println("✅ Ticket booked successfully!");
        System.out.println("Your booking reference: REF" + (ticketCount + 1000));
    }
    
    private void processPayment(double amount, int method) {
        switch (method) {
            case 1:
                System.out.print("Enter credit card number: ");
                String cardNumber = scanner.nextLine();
                System.out.print("Enter expiry date (MM/YY): ");
                String expiry = scanner.nextLine();
                System.out.print("Enter CVV: ");
                String cvv = scanner.nextLine();
                System.out.printf("Payment of $%.2f processed successfully via Credit Card!\n", amount);
                break;
            case 2:
                System.out.print("Enter debit card number: ");
                String debitNumber = scanner.nextLine();
                System.out.print("Enter PIN: ");
                String pin = scanner.nextLine();
                System.out.printf("Payment of $%.2f processed successfully via Debit Card!\n", amount);
                break;
            case 3:
                System.out.printf("Please prepare $%.2f for cash payment at the counter.\n", amount);
                break;
            default:
                System.out.println("Invalid payment method!");
        }
    }
    
    private void displaySeatingChart() {
        System.out.println("\n=== SEATING CHART ===");
        System.out.println("  1 2 3 4 5 6 7 8 9 10");
        for (int i = 0; i < 5; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < 10; j++) {
                System.out.print(seats[i][j] ? "X " : "O ");
            }
            System.out.println();
        }
        System.out.println("O = Available, X = Booked");
    }
    
    private void viewBookings() {
        if (ticketCount == 0) {
            System.out.println("No bookings found!");
            return;
        }
        
        System.out.println("\n=== YOUR BOOKINGS ===");
        for (int i = 0; i < ticketCount; i++) {
            System.out.println((i + 1) + ". " + bookedTickets[i]);
        }
    }
    
    private void cancelTicket() {
        if (ticketCount == 0) {
            System.out.println("No bookings to cancel!");
            return;
        }
        
        viewBookings();
        int bookingNum = getIntInput("Enter booking number to cancel: ") - 1;
        
        if (bookingNum < 0 || bookingNum >= ticketCount) {
            System.out.println("Invalid booking number!");
            return;
        }
        
        // Extract seat information from booking details
        String booking = bookedTickets[bookingNum];
        // This is a simplified extraction - in real application, use proper parsing
        System.out.println("Cancelling booking: " + booking);
        
        // Remove the booking
        for (int i = bookingNum; i < ticketCount - 1; i++) {
            bookedTickets[i] = bookedTickets[i + 1];
        }
        bookedTickets[--ticketCount] = null;
        
        System.out.println("✅ Booking cancelled successfully!");
        System.out.println("Refund will be processed within 3-5 business days.");
    }
    
    private int getIntInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number!");
            scanner.next();
            System.out.print(message);
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return input;
    }
    
    public static void main(String[] args) {
        TicketBookingSystem system = new TicketBookingSystem();
        system.start();
    }
}