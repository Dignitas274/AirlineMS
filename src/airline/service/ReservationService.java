package airline.service;
import airline.model.*;
import airline.model.notification.*;
import airline.model.payment.Payment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class ReservationService {
    private NotificationService notificationService;
    public ReservationService() {
        this.notificationService = new NotificationService();
    }
    public FlightReservation createReservation(
            FlightInstance flightInstance,
            List<Passenger> passengers,
            List<FlightSeat> seats,
            Itinerary itinerary) {

        String resNumber = "RES-" + UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        FlightReservation reservation =
                new FlightReservation(resNumber, flightInstance);

        for (int i = 0; i < passengers.size() && i < seats.size(); i++) {
            reservation.assignSeat(passengers.get(i), seats.get(i));
        }
        flightInstance.addReservation(reservation);
        itinerary.addReservation(reservation);
        System.out.println("\n[ReservationService] Reservation created: "
                + resNumber);
        return reservation;
    }

    public boolean completeBooking(Itinerary itinerary, Payment payment,
                                   Customer customer) {
        boolean reserved = itinerary.makeReservation();
        if (!reserved) return false;

        boolean paid = itinerary.makePayment(payment);
        if (!paid) return false;

        String msg = "Your booking is confirmed! Itinerary: "
                + itinerary.getStartingAirport().getCode()
                + " → " + itinerary.getFinalAirport().getCode();

        Notification confirmation = new EmailNotification(
                1, msg, customer.getEmail());
        notificationService.sendNotification(confirmation);

        return true;
    }

    public boolean cancelReservation(FlightReservation reservation,
                                     Customer customer) {
        reservation.cancel();

        Date departure = reservation.getFlight().getDepartureTime();
        long hoursUntilFlight =
                (departure.getTime() - System.currentTimeMillis())
                        / (1000 * 60 * 60);

        String msg;
        if (hoursUntilFlight > 24) {
            msg = "Reservation " + reservation.getReservationNumber()
                    + " cancelled. A refund has been issued.";
            System.out.println("[ReservationService] Refund ISSUED.");
        } else {
            msg = "Reservation " + reservation.getReservationNumber()
                    + " cancelled. No refund — cancelled within 24h of departure.";
            System.out.println("[ReservationService] No refund issued.");
        }

        Notification cancellationNote = new SmsNotification(
                2, msg, customer.getPhone());
        notificationService.sendNotification(cancellationNote);

        return true;
    }
}
