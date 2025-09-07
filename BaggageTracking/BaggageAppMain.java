package BaggageTracking;

public class BaggageAppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Passenger p1 = new Passenger("P001", "PunithaVizhi", "AI123", "717824p242@kce.ac.in");
		Baggage b1 = new Baggage("BAG1001", 23.5, p1);


		BaggageService service = new BaggageService();
		service.registerBag(b1);


		Checkpoint c1 = new Checkpoint("C1", "Check-in");
		Checkpoint c2 = new Checkpoint("C2", "Security");
		Checkpoint c3 = new Checkpoint("C3", "Loading");


		// Update movements (demonstrating overloading)
		service.updateMovement("BAG1001", c1);
		service.updateMovement("BAG1001", c2.getName());
		service.updateMovement("BAG1001", c3);


		// Locate bag
		System.out.println(service.locateBag("BAG1001"));


		// Raise claim (loss)
		Claim lossClaim = new LossClaim("CL001", b1, p1);
		service.raiseClaim(lossClaim);


		// Raise claim (damage)
		Claim damageClaim = new DamageClaim("CL002", b1, p1);
		service.raiseClaim(damageClaim);


		// Print history
		service.printBagHistory("BAG1001");


		// Print claims
		for (Claim c : p1.getClaims()) {
		System.out.println(c);
		}
	}

}
