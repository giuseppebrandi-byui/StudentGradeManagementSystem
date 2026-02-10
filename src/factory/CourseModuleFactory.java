package factory;
import java.util.List;
import java.util.Arrays;
import domain.*;

public class CourseModuleFactory {
	// Set the threshold to a constant equal to 73
	private static final int DEFAULT_PASS_THRESHOLD = 73;
	private CourseModuleFactory() {
		
	}

	public static CourseModule fromCSV(
		String csv
	) {
		var fileElements = csv.split(",");
		if (fileElements.length < 4) { 
			throw new IllegalArgumentException("Invalid csv line!: " + csv);
		}
		// Save the name in a variable
		var nameMajor = fileElements[0];
		// Save CSE in a variable
		var codeCourse = fileElements[1];
		// Save the number of course work in a variable
		var numCourses = Integer.parseInt(fileElements[2]);
		// Create a list of grade weights
		List<Integer>points = Arrays.stream(fileElements, 3, fileElements.length)
				.map(Integer::parseInt)
				.toList();
		return new CourseModule(nameMajor, codeCourse, numCourses, points, DEFAULT_PASS_THRESHOLD);
	}
}
