
package BaggageTracking;
import java.util.*;
public class Passenger {
	private String paxId;
	private String name;
	private String flightNo;
	private String contact;
	private List<Claim> claims;


	public Passenger(String paxId, String name, String flightNo, String contact) {
	this.paxId = paxId;
	this.name = name;
	this.flightNo = flightNo;
	this.contact = contact;
	this.claims = new ArrayList<>();
	}


	public String getPaxId() { return paxId; }
	public String getName() { return name; }
	public String getFlightNo() { return flightNo; }
	public String getContact() { return contact; }


	public void addClaim(Claim claim) {
	claims.add(claim);
	}


	public List<Claim> getClaims() {
	return claims;
	}


	@Override
	public String toString() {
	return name + " (" + paxId + ") Flight: " + flightNo;
	}


}
