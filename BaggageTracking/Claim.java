package BaggageTracking;

public abstract class Claim {
	protected String claimId;
	protected Baggage baggage;
	protected Passenger passenger;
	protected double amount;
	protected boolean settled;


	public Claim(String claimId, Baggage baggage, Passenger passenger) {
	this.claimId = claimId;
	this.baggage = baggage;
	this.passenger = passenger;
	this.settled = false;
	}


	public abstract void settle(); // Polymorphism (overridden in child classes)


	public String getClaimId() { return claimId; }
	public boolean isSettled() { return settled; }


	@Override
	public String toString() {
	return "Claim[" + claimId + "] for Bag: " + baggage.getBagTag()  + System.lineSeparator()+System.lineSeparator()+ " Settled: " + settled + " Amount: " + amount +System.lineSeparator();
	}

}
