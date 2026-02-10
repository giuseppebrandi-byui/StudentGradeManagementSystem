package factory;
import java.util.List;
import java.util.Map;
import domain.*;
import java.io.IOException;
import java.nio.file.*;

public class StudentModuleResultCSVReader {
	private StudentModuleResultCSVReader() {
		
	}
	public static List<StudentModuleResult>read(Path csvPath, 
			Map<String, Student> studentsByName, 
			Map<String, CourseModule> modulesByCode) 
					throws IOException {
		try (var lines = Files.lines(csvPath)) {
			return lines.filter(line -> !line.isBlank())
					.map(line -> dataEstractor(line, studentsByName, modulesByCode)).toList();
		}
	}
	private static StudentModuleResult dataEstractor(
		String csvLine, Map<String, Student> studentsByName, Map<String, CourseModule> modulesByCode) {
		var fileElements = csvLine.split(",");
		String studentName = fileElements[0];
		String courseCode = fileElements[1];
		Student student = studentsByName.get(studentName);
		CourseModule module = modulesByCode.get(courseCode);
		return StudentModuleResultCSVFactory.fromCSV(csvLine, student, module);
		
	}
}
