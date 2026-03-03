package Services;
import java.util.*;
import Model.Flights;
import Exceptions.FlightsNotFoundException;

public class FlightService {

	 private Map<String,Flights> flights = new HashMap<>();
	
	public FlightService()
	{
		flights.put("f101", new Flights("f101","delhi","bangaluru",20,10000.0));
		flights.put("f102", new Flights("f102","bangaluru","Noida",10,9500.0));
		flights.put("f103", new Flights("f103","hyderabad","bangaluru",5,5000.0));
	}
	
	public Flights searchFlights(String flightid) throws FlightsNotFoundException{
		 
		Flights flight = flights.get(flightid);
		if(flightid==null)
		{
			throw new FlightsNotFoundException("Flight not found");
		}
		return flight;
	}
	
	public Map<String,Flights> searchFlights(String origin,String destination){
		
		Map<String,Flights> result = new HashMap<>();
		for(Flights flight : flights.values())
		{
			if(flight.getOrigin().equalsIgnoreCase(origin) && flight.getDestination().equalsIgnoreCase(destination))
				result.put(flight.getFlightid(), flight);	
		}
		
		return result;
	}
}
