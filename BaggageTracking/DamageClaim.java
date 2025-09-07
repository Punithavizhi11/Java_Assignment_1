package BaggageTracking;

public class DamageClaim extends Claim {
	public DamageClaim(String claimId, Baggage baggage, Passenger passenger) {
		super(claimId, baggage, passenger);
		}


		@Override
		public void settle() {
		this.amount = 200.0; // Lower payout for damage
		this.settled = true;
		baggage.markDamaged();
		}

}
