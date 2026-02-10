package domain;
import java.util.List;

public record Student(
		String name,
		int age,
		List <String> moduleCodes
		
) {
		public Student {
			// Make an immutable defensive copy to prevent external modifications.
			moduleCodes = List.copyOf(moduleCodes);
		}
		// TODO: copy public String toString() {...
}
