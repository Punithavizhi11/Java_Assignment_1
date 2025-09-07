package BaggageTracking;
import java.util.*;
public class Baggage {
	private String bagTag;
	private double weight;
	private Passenger owner;
	private List<String> route;
	private String status;


	public Baggage(String bagTag, double weight, Passenger owner) {
	this.bagTag = bagTag;
	this.weight = weight;
	this.owner = owner;
	this.route = new ArrayList<>();
	this.status = "Checked-in";
	}


	public String getBagTag() { return bagTag; }
	public double getWeight() { return weight; }
	public Passenger getOwner() { return owner; }
	public String getStatus() { return status; }


	// Encapsulation: controlled status update
	public void updateStatus(String checkpointName) {
	this.status = "At " + checkpointName;
	route.add(checkpointName);
	}


	public List<String> getRoute() { return route; }


	public void markLost() { this.status = "Lost"; }
	public void markDamaged() { this.status = "Damaged"; }


	@Override
	public String toString() {
	return "Bag[" + bagTag + "] "+  System.lineSeparator() + System.lineSeparator()+ " Owner: " + owner.getName() +  System.lineSeparator() + System.lineSeparator() + " Status: " + status;
	}
	

}
