package Question2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=== Flight Booking System - Student ID: 27280===\n");

            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Airport Name: ");
            String airportName = scanner.nextLine();

            System.out.print("Enter Airport Code (3 uppercase letters): ");
            String code = scanner.nextLine();

            System.out.print("Enter Location: ");
            String location = scanner.nextLine();

            System.out.print("Enter Airline Name: ");
            String airlineName = scanner.nextLine();

            System.out.print("Enter Airline Code (2-4 letters): ");
            String airlineCode = scanner.nextLine();

            System.out.print("Enter Contact Email: ");
            String contactEmail = scanner.nextLine();

            System.out.print("Enter Flight Number: ");
            String flightNumber = scanner.nextLine();

            System.out.print("Enter Departure: ");
            String departure = scanner.nextLine();

            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();

            System.out.print("Enter Base Fare: ");
            double baseFare = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Pilot Name: ");
            String pilotName = scanner.nextLine();

            System.out.print("Enter License Number: ");
            String licenseNumber = scanner.nextLine();

            System.out.print("Enter Experience Years: ");
            int experienceYears = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Crew Name: ");
            String crewName = scanner.nextLine();

            System.out.print("Enter Role: ");
            String role = scanner.nextLine();

            System.out.print("Enter Shift (Day/Night): ");
            String shift = scanner.nextLine();

            System.out.print("Enter Passenger Name: ");
            String passengerName = scanner.nextLine();

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Gender: ");
            String gender = scanner.nextLine();

            System.out.print("Enter Contact: ");
            String contact = scanner.nextLine();

            System.out.print("Enter Seat Number: ");
            String seatNumber = scanner.nextLine();

            System.out.print("Enter Travel Class (Economy/Business/First): ");
            String travelClass = scanner.nextLine();

            System.out.print("Enter Payment Method: ");
            String paymentMethod = scanner.nextLine();

            System.out.print("Enter Amount Paid: ");
            double amountPaid = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Ticket Number: ");
            String ticketNumber = scanner.nextLine();

            LocalDate today = LocalDate.now();

            Ticket ticket = new Ticket(id, today, today, airportName, code, location,
                    airlineName, airlineCode, contactEmail,
                    flightNumber, departure, destination, baseFare,
                    pilotName, licenseNumber, experienceYears,
                    crewName, role, shift,
                    passengerName, age, gender, contact,
                    today, seatNumber, travelClass,
                    today, paymentMethod, amountPaid,
                    ticketNumber, today);

            ticket.displayTicket();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + " - Student ID: 27280");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage() + " - Student ID: 27280");
        } finally {
            scanner.close();
        }
    }
}