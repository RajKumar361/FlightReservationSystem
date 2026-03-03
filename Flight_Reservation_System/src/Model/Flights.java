package Model;

public class Flights {

	
	private String flightid;
	private String origin;
	private String destination;
	private int available_seats;
	private double fare;
	
	public Flights(String flightid, String origin, String destination, int available_seats, double fare) {
		
		this.flightid = flightid;
		this.origin = origin;
		this.destination = destination;
		this.available_seats = available_seats;
		this.fare = fare;
	}

	public String getFlightid() {
		return flightid;
	}

	

	public String getOrigin() {
		return origin;
	}

	

	public String getDestination() {
		return destination;
	}

	

	public int getAvailable_seats() {
		return available_seats;
	}

	
	public double getFare() {
		return fare;
	}
	 
	public void decreaseSeats()
	{
		available_seats--;
	}

	
}
