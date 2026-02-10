package factory;
import java.util.List;
import java.util.Arrays;
import domain.*;

public final class StudentModuleResultCSVFactory {
	public static StudentModuleResult fromCSV(
		String csv,
		Student student,
		CourseModule module
	) {
		var fileElements = csv.split(",");
		if (!fileElements[0].equals(student.name())) {
			throw new IllegalArgumentException("The student name does not match!");
		}
		if (!fileElements[1].equals(module.code())) {
			throw new IllegalArgumentException("The course code does not correspond!");
		}
		List<Double>grades = Arrays.stream(fileElements, 2, fileElements.length)
				.map(String::trim)
				.map(Double::parseDouble)
				.toList();
		
		return new StudentModuleResult(student, module, grades);
	}
}


