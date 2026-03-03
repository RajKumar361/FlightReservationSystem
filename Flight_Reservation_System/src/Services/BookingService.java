package Services;

import java.util.ArrayList;
import java.util.List;

import Model.*;
import Exceptions.SeatsUnavailableException;

public class BookingService {

	private List<Booking> bookings = new ArrayList<>();
	
	private int seatcount = 0;
	
	public Booking bookFlights(Flights flight,Passengers passenger) throws SeatsUnavailableException{
		
		if(flight.getAvailable_seats()<=0)
		{
			throw new SeatsUnavailableException("Seats are fulled or not available");
		}
		seatcount++;
		flight.decreaseSeats();
		Booking booking = new Booking("B"+seatcount, flight.getFlightid(), passenger, seatcount);
		bookings.add(booking);
		return booking;
	}
	public List<Booking> getBookings()
	{
		return bookings;
	}
}
