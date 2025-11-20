package Question2;

import java.time.LocalDate;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate, String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public String getTicketNumber() { return ticketNumber; }
    public LocalDate getIssueDate() { return issueDate; }

    public double calculateFare() {
        double fare = getBaseFare();
        double taxes = fare * 0.15;
        double discount = 0;

        if (getTravelClass().equals("Business")) {
            fare *= 1.5;
        } else if (getTravelClass().equals("First")) {
            fare *= 2.0;
        }

        if (getAge() < 12) {
            discount = fare * 0.25;
        } else if (getAge() > 60) {
            discount = fare * 0.10;
        }

        return fare + taxes - discount;
    }

    public void displayTicket() {
        System.out.println("\n========================================");
        System.out.println("      FLIGHT TICKET - 27280");
        System.out.println("========================================");
        System.out.println("Ticket Number: " + ticketNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("----------------------------------------");
        System.out.println("Airport: " + getAirportName() + " [" + getCode() + "]");
        System.out.println("Location: " + getLocation());
        System.out.println("Airline: " + getAirlineName() + " (" + getAirlineCode() + ")");
        System.out.println("Contact Email: " + getContactEmail());
        System.out.println("----------------------------------------");
        System.out.println("Flight Number: " + getFlightNumber());
        System.out.println("From: " + getDeparture());
        System.out.println("To: " + getDestination());
        System.out.println("Base Fare: RWF " + getBaseFare());
        System.out.println("----------------------------------------");
        System.out.println("Pilot: " + getPilotName());
        System.out.println("License: " + getLicenseNumber());
        System.out.println("Experience: " + getExperienceYears() + " years");
        System.out.println("Cabin Crew: " + getCrewName() + " (" + getRole() + ")");
        System.out.println("Shift: " + getShift());
        System.out.println("----------------------------------------");
        System.out.println("Passenger: " + getPassengerName());
        System.out.println("Age: " + getAge() + " | Gender: " + getGender());
        System.out.println("Contact: " + getContact());
        System.out.println("Seat: " + getSeatNumber());
        System.out.println("Class: " + getTravelClass());
        System.out.println("Booking Date: " + getBookingDate());
        System.out.println("----------------------------------------");
        System.out.println("Payment Date: " + getPaymentDate());
        System.out.println("Payment Method: " + getPaymentMethod());
        System.out.println("Amount Paid: RWF " + getAmountPaid());
        System.out.println("----------------------------------------");
        System.out.println("TOTAL FARE: RWF " + String.format("%.2f", calculateFare()));
        System.out.println("Student ID: 27280");
        System.out.println("========================================\n");
    }
}