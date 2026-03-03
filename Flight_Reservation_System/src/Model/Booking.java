package Model;

public class Booking {

	private String bid;
	private String flightid;
	private Passengers passenger;
	private int seatNumber;
	
	public Booking(String bid, String flightid, Passengers passenger, int seatNumber) {
		
		this.bid = bid;
		this.flightid = flightid;
		this.passenger = passenger;
		this.seatNumber = seatNumber;
	}

	public String getBid() {
		return bid;
	}


	public String getFlightid() {
		return flightid;
	}

	

	public Passengers getPassenger() {
		return passenger;
	}

	
	public int getSeatNumber() {
		return seatNumber;
	}

	
	
}
