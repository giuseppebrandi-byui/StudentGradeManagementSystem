package domain;
import java.util.Arrays;
import java.util.List;

// Create a record // https://www.theserverside.com/video/How-Java-17-records-work
public record CourseModule (
	String name,
	String code,
	int assignments,
	List <Integer> importance,
	int passThreshold
) {
	
	public CourseModule {
		// If the data is wrong, stop the application
		if (assignments != importance.size()) {
			throw new IllegalArgumentException("Importance count does not match the number of assignments!");
		}
		
		// Create an immutable defensive copy of the list to prevent external modifications of the record's state.
		importance = List.copyOf(importance);
	}
	
	// Stream through all grade values and find the matching grade
	public Grade gradeFor(double finalScore) {
		// Take all grades in the Grade.java file
		return Arrays.stream(Grade.values())
				.filter(g -> g.matches(finalScore))
				.findFirst()
				// Fallback to F if no grade matches
				.orElse(Grade.F);
	}
	
}
