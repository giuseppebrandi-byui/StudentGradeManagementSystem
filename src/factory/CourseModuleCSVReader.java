package factory;
import java.util.List;
import domain.*;
import java.io.IOException;
import java.nio.file.*;

public class CourseModuleCSVReader {
	private CourseModuleCSVReader() {
		
	}
	
	// Reads a CSV file and converts each non-blank line into a CourseModule object.
	public static List<CourseModule> read(Path csvPath) throws IOException {
		try (var lines = Files.lines(csvPath)) {
			// Ignore empty or blank lines in the CSV file
			return lines.filter(line -> !line.isBlank())
					// Convert each CSV line into a CourseModule object
					.map(CourseModuleFactory::fromCSV)
					// Collect all CourseModule objects into a List
					.toList();
		}
	} 
}
