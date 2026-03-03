package FlightReservation;
import java.util.Scanner;
import java.util.List;
import java.util.Map;
import Model.*;
import Services.*;
import Exceptions.*;

public class FlightReservationApp {

	public static void main(String[] args) {

		FlightService flightService = new FlightService();
		BookingService bookingService = new BookingService();
		Scanner sc = new Scanner(System.in);

		while(true)
		{
			System.out.println("-----FLIGHT RESERVATION APP------");
			System.out.println();
			System.out.println("1. Search Flights");
			System.out.println("2. Book Flights");
			System.out.println("3. View Bookings");
			System.out.println("4. Exit");

			System.out.println("Enter your choice");
			switch(sc.nextInt())
			{
			case 1 :
				sc.nextLine();
				System.out.print("Enter Origin: ");
				String origin = sc.nextLine();
				System.out.println();
				System.out.print("Enter Destination: ");
				String destination = sc.nextLine();


				Map<String, Flights> flightsFound = flightService.searchFlights(origin, destination);
				if (flightsFound.isEmpty()) {
					System.out.println("No flights found.");
				} else {

					System.out.println("Flights Found:");
					for (Flights flight : flightsFound.values()) {
						System.out.printf("- Flight ID: %s, Fare: ₹%.2f, Seats: %d%n", flight.getFlightid(), flight.getFare(), flight.getAvailable_seats());
					}
				}
				break;

			case 2 :
				sc.nextLine();
				System.out.print("Enter Flight ID: ");
				String flightId = sc.nextLine();
				try {
					Flights flightToBook = flightService.searchFlights(flightId);
					System.out.print("Enter Passenger Name: ");
					String name = sc.nextLine();
					System.out.print("Enter Age: ");
					int age = sc.nextInt();
					sc.nextLine(); 
					System.out.print("Enter Passport Number: ");
					String passportNumber = sc.nextLine();

					Passengers passenger = new Passengers(name, age, passportNumber);
					Booking booking = bookingService.bookFlights(flightToBook, passenger);
					System.out.printf("Booking Confirmed. Seat Number: %d, Booking ID: %s%n", booking.getSeatNumber(), booking.getBid());
				} catch (FlightsNotFoundException e) {
					System.out.println(e.getMessage());
				} catch (SeatsUnavailableException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 3:

				System.out.println("Current Bookings:");
				List<Booking> bookings = bookingService.getBookings();
				if(bookings.isEmpty())
					System.out.println("No bookings");
				else {
					for(Booking booking:bookings)
					{
						System.out.printf(
								"Booking ID: %s, Flight ID: %s, Passenger: %s, Seat Number: %d%n",
								booking.getBid(),
								booking.getFlightid(),
								booking.getPassenger().getName(),
								booking.getSeatNumber()
								);
					}

				}
				break;

			case 4:

				System.out.println("Thank you for using the Flight Reservation System!");
				sc.close();
				return;

			default:
				System.out.println("Invalid option. Please try again.");

			}

		}
	}
}
