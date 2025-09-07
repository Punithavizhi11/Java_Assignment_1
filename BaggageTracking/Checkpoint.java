package BaggageTracking;
import java.time.*;
public class Checkpoint {
	private String id;
	private String name; // Check-in, Security, Loading, etc.
	private LocalDateTime timestamp;


	public Checkpoint(String id, String name) {
	this.id = id;
	this.name = name;
	this.timestamp = LocalDateTime.now();
	}


	public String getId() { return id; }
	public String getName() { return name; }
	public LocalDateTime getTimestamp() { return timestamp; }


	@Override
	public String toString() {
	return name + " (" + timestamp + ")";
	}

}
