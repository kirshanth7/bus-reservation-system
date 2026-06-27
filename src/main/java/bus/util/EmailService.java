package bus.util;

import bus.model.Booking;

/**
 * Simulated email sender.
 * To enable real email: replace the body of sendConfirmation()
 * with JavaMail / Jakarta Mail API calls using SMTP credentials.
 */
public class EmailService {

    public static void sendConfirmation(Booking booking) {
        System.out.println("\n📧 [EMAIL SERVICE] Sending confirmation email...");

        String to      = booking.getPassenger().getEmail();
        String subject = "Booking Confirmed – " + booking.getBookingNumber();

        String body =
            "Dear " + booking.getPassenger().getName() + ",\n\n" +
            "Your bus ticket has been confirmed.\n\n" +
            "Booking Number : " + booking.getBookingNumber() + "\n" +
            "Bus            : " + booking.getBus().getBusName() + "\n" +
            "From           : " + booking.getBus().getFrom() + "\n" +
            "To             : " + booking.getBus().getTo() + "\n" +
            "Travel Date    : " + booking.getTravelDate() + "\n" +
            "Departure      : " + booking.getBus().getDepartureTime() + "\n" +
            "Seat Number    : " + booking.getSeatNumber() + "\n" +
            "Amount Paid    : Rs. " + String.format("%.2f", booking.getAmountPaid()) + "\n\n" +
            "Have a safe journey!\n" +
            "– Bus Reservation System";

        // ── Simulated output ──────────────────────────────────────
        System.out.println("   To      : " + to);
        System.out.println("   Subject : " + subject);
        System.out.println("   Body    :");
        for (String line : body.split("\n"))
            System.out.println("      " + line);
        System.out.println("   ✔ Email sent successfully (simulated).\n");
    }

    public static void sendCancellation(Booking booking) {
        System.out.println("\n📧 [EMAIL SERVICE] Sending cancellation email...");
        System.out.println("   To      : " + booking.getPassenger().getEmail());
        System.out.println("   Subject : Booking Cancelled – " + booking.getBookingNumber());
        System.out.println("   ✔ Cancellation email sent (simulated).\n");
    }
}
