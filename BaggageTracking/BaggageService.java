package BaggageTracking;
import java.util.*;
public class BaggageService {
	private Map<String, Baggage> baggageRegistry;


	public BaggageService() {
	baggageRegistry = new HashMap<>();
	}


	// Register a new bag
	public void registerBag(Baggage baggage) {
	baggageRegistry.put(baggage.getBagTag(), baggage);
	}


	// Method Overloading: updateMovement by ID or by Checkpoint
	public void updateMovement(String bagTag, String checkpointName) {
	Baggage bag = baggageRegistry.get(bagTag);
	if (bag != null) {
	bag.updateStatus(checkpointName);
	}
	}


	public void updateMovement(String bagTag, Checkpoint checkpoint) {
	Baggage bag = baggageRegistry.get(bagTag);
	if (bag != null) {
	bag.updateStatus(checkpoint.getName() + " at " + checkpoint.getTimestamp());
	}
	}


	public Baggage locateBag(String bagTag) {
	return baggageRegistry.get(bagTag);
	}


	// Raise claim
	public void raiseClaim(Claim claim) {
	claim.passenger.addClaim(claim);
	claim.settle();
	}


	public void printBagHistory(String bagTag) {
	Baggage bag = baggageRegistry.get(bagTag);
	if (bag != null) {
		System.out.println();
		System.out.println();
	System.out.println("Route history for Bag[" + bagTag + "]: " + bag.getRoute() );
	System.out.println();
	System.out.println();
	}
	}

}
