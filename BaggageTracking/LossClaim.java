package BaggageTracking;

public class LossClaim extends Claim{
	public LossClaim(String claimId, Baggage baggage, Passenger passenger) {
		super(claimId, baggage, passenger);
		}


		@Override
		public void settle() {
		this.amount = 500.0; // Flat payout for lost baggage
		this.settled = true;
		baggage.markLost();
		}

}
